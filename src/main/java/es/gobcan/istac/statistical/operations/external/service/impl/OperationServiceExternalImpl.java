package es.gobcan.istac.statistical.operations.external.service.impl;

import java.lang.invoke.MethodHandles;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.siemac.edatos.core.common.util.shared.UrnUtils;
import org.siemac.metamac.rest.common.v1_0.domain.Resource;
import org.siemac.metamac.rest.statistical_operations.v1_0.domain.Instances;
import org.siemac.metamac.rest.statistical_operations.v1_0.domain.Operations;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import es.gobcan.istac.statistical.operations.external.mapper.OperationsExternalRestMapper;
import es.gobcan.istac.statistical.operations.external.service.ApiRequestHelper;
import es.gobcan.istac.statistical.operations.external.service.MetadataService;
import es.gobcan.istac.statistical.operations.external.service.OperationService;
import es.gobcan.istac.statistical.operations.external.web.dto.Instance;
import es.gobcan.istac.statistical.operations.external.web.dto.Operation;

@Service
@ConditionalOnProperty(value = "application.installationType", havingValue = "EXTERNAL")
public class OperationServiceExternalImpl extends ApiRequestHelper implements OperationService {

    private static final String OPERATION_ID_URI_TEMPLATE        = "/{operation-id}";
    private static final String OPERATION_INSTANCES_URI_TEMPLATE = OPERATION_ID_URI_TEMPLATE + "/instances";
    private static final String OPERATION_INSTANCE_URI_TEMPLATE  = OPERATION_INSTANCES_URI_TEMPLATE + "/{instance-id}";

    private final Logger log = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private MetadataService metadataService;

    @Override
    public Operation findOperation(String operationId) {
        org.siemac.metamac.rest.statistical_operations.v1_0.domain.Operation operation = getForObject(getOperationsApiUrl().path(OPERATION_ID_URI_TEMPLATE).buildAndExpand(operationId).toUriString(),
            org.siemac.metamac.rest.statistical_operations.v1_0.domain.Operation.class);
        Operation operationDto = OperationsExternalRestMapper.operationToDto(operation);
        return operationDto;
    }

    @Override
    public List<? extends Resource> findBySubjectArea(String nestedId, String categorySchemeUrn) {
        log.debug("Find operations by subject area: {}", nestedId);

        return findBySubjectArea(nestedId, categorySchemeUrn, false, false, false, false);
    }

    @Override
    public List<? extends Resource> findBySubjectAreaAndChildren(String nestedId, String categorySchemeUrn, Boolean featured, Boolean newness) {
        log.debug("Find operations by subject area or descendants of that subject area: {}", nestedId);

        return findBySubjectArea(nestedId, categorySchemeUrn, true, true, featured, newness);
    }

    public List<? extends Resource> findBySubjectArea(String nestedId, String categorySchemeUrn, boolean includeDescendants, boolean diffusionPublicationVisible , Boolean featured, Boolean newness) {
        String categorySchemeUrnWithoutPrefix = UrnUtils.removePrefix(categorySchemeUrn);

        String queryParam = String.format("SUBJECT_AREA_URN EQ \"urn:sdmx:org.sdmx.infomodel.categoryscheme.Category=%s.%s\"", categorySchemeUrnWithoutPrefix, nestedId);
        if (includeDescendants) {
            queryParam = "(" + queryParam + String.format(" OR SUBJECT_AREA_URN LIKE \"urn:sdmx:org.sdmx.infomodel.categoryscheme.Category=%s.%s.\"", categorySchemeUrnWithoutPrefix, nestedId) + ")";
        }
        if (diffusionPublicationVisible) {
            queryParam += " AND DIFFUSION_PUBLICATION_VISIBLE EQ \"TRUE\"";
        }
        if (featured != null && featured) {
            String today = ZonedDateTime.now(ZoneOffset.UTC).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            queryParam += " AND FEATURED_UNTIL_DATE GE \"" + today + "\"";
        }
        if (newness != null && newness) {
            String today = ZonedDateTime.now(ZoneOffset.UTC).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            queryParam += " AND NEWNESS_UNTIL_DATE GE \"" + today + "\"";
        }

        String operationsEndpointUrl = getOperationsApiUrl()
                                           .queryParam("query", queryParam)
                                           .queryParam("fields", "+description,+featuredUntilDate")
                                           .queryParam("limit", 1000)
                                           .buildAndExpand(categorySchemeUrnWithoutPrefix, nestedId)
                                           .toUriString();

        Operations operations = getForObject(operationsEndpointUrl, Operations.class);
        return operations.getOperations();
    }

    @Override
    public List<Resource> findOperationInstances(String operationId) {
        String operationInstancesEndpointUrl = getOperationsApiUrl().path(OPERATION_INSTANCES_URI_TEMPLATE)
                                                   .queryParam("fields", "+description")
                                                   .queryParam("limit", 1000)
                                                   .buildAndExpand(operationId).toUriString();

        Instances instances = getForObject(operationInstancesEndpointUrl, Instances.class);
        return OperationsExternalRestMapper.listBaseToResourcesDto(instances.getInstances());
    }

    @Override
    public Instance findOperationInstance(String operationId, String instanceId) {
        org.siemac.metamac.rest.statistical_operations.v1_0.domain.Instance instance = getForObject(
            getOperationsApiUrl().path(OPERATION_INSTANCE_URI_TEMPLATE).buildAndExpand(operationId, instanceId).toUriString(),
            org.siemac.metamac.rest.statistical_operations.v1_0.domain.Instance.class);
        return OperationsExternalRestMapper.instanceToDto(instance);
    }

    private UriComponentsBuilder getOperationsApiUrl() {
        return UriComponentsBuilder.fromHttpUrl(metadataService.getOperationsExternalApi());
    }

}
