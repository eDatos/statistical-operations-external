package es.gobcan.istac.statistical.operations.external.service.impl;

import java.lang.invoke.MethodHandles;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.siemac.edatos.core.common.util.shared.UrnUtils;
import org.siemac.metamac.rest.common.v1_0.domain.Resource;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Families;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Instances;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Operations;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import es.gobcan.istac.statistical.operations.external.mapper.OperationsInternalRestMapper;
import es.gobcan.istac.statistical.operations.external.service.ApiRequestHelper;
import es.gobcan.istac.statistical.operations.external.service.MetadataService;
import es.gobcan.istac.statistical.operations.external.service.OperationService;
import es.gobcan.istac.statistical.operations.external.web.dto.Instance;
import es.gobcan.istac.statistical.operations.external.web.dto.Operation;
import es.gobcan.istac.statistical.operations.external.web.dto.PagedResult;

@Service
@ConditionalOnProperty(value = "application.installationType", havingValue = "INTERNAL")
public class OperationServiceInternalImpl extends ApiRequestHelper implements OperationService {

    private static final String OPERATION_ID_URI_TEMPLATE        = "/{operation-id}";
    private static final String OPERATION_INSTANCES_URI_TEMPLATE = OPERATION_ID_URI_TEMPLATE + "/instances";
    private static final String OPERATION_INSTANCE_URI_TEMPLATE  = OPERATION_INSTANCES_URI_TEMPLATE + "/{instance-id}";
    private static final String OPERATION_FAMILIES_URI_TEMPLATE  = OPERATION_ID_URI_TEMPLATE + "/families";

    private final Logger        log                              = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private MetadataService     metadataService;

    @Override
    public Operation findOperation(String operationId) {
        org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Operation operation = getForObject(
                getOperationsApiUrl().path(OPERATION_ID_URI_TEMPLATE).queryParam("fields", "+contactDetails").buildAndExpand(operationId).toUriString(),
                org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Operation.class);
        Operation operationDto = OperationsInternalRestMapper.operationToDto(operation);
        return operationDto;
    }
    @Override
    public PagedResult<Resource> findBySubjectAreaAndChildren(String nestedId, String categorySchemeUrn, Boolean featured, Boolean newness, int page, int size) {

        log.debug("Find operations by subject area or descendants (internal): {}", nestedId);

        int offset = page * size;

        Operations operations = findBySubjectArea(nestedId, categorySchemeUrn, true, true, featured, newness, size, offset);

        List<Resource> content = OperationsInternalRestMapper.listBaseToResourcesDto(operations.getOperations());

        int total = operations.getTotal() != null ? operations.getTotal().intValue() : content.size();

        return new PagedResult<>(content, page, size, total);
    }

    public Operations findBySubjectArea(String nestedId, String categorySchemeUrn, boolean includeDescendants, boolean diffusionPublicationVisible, Boolean featured, Boolean newness, int limit,
            int offset) {

        String categorySchemeUrnWithoutPrefix = UrnUtils.removePrefix(categorySchemeUrn);

        String urn = String.format("urn:sdmx:org.sdmx.infomodel.categoryscheme.Category=%s.%s",
            categorySchemeUrnWithoutPrefix, nestedId);

        String queryParam = String.format("SUBJECT_AREA_URN EQ \"%s\" OR SECONDARY_SUBJECT_AREA_URN EQ \"%s\"",
            urn, urn) + ")";

        if (includeDescendants) {
            queryParam = "(" + queryParam + String.format(" OR SUBJECT_AREA_URN LIKE \"urn:sdmx:org.sdmx.infomodel.categoryscheme.Category=%s.%s.\"", categorySchemeUrnWithoutPrefix, nestedId) + ")";
        }
        if (diffusionPublicationVisible) {
            queryParam += " AND DIFFUSION_PUBLICATION_VISIBLE EQ \"TRUE\"";
        }
        List<String> orConditions = new ArrayList<>();

        if (featured != null && featured) {
            String today = ZonedDateTime.now(ZoneOffset.UTC).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            orConditions.add("FEATURED_UNTIL_DATE GE \"" + today + "\"");
        }

        if (newness != null && newness) {
            String today = ZonedDateTime.now(ZoneOffset.UTC).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            orConditions.add("NEWNESS_UNTIL_DATE GE \"" + today + "\"");
        }

        if (!orConditions.isEmpty()) {
            String orClause = String.join(" OR ", orConditions);
            queryParam += " AND (" + orClause + ")";
        }

        String operationsEndpointUrl = getOperationsApiUrl().queryParam("query", queryParam).queryParam("fields", "+description,+featuredUntilDate,+newnessUntilDate").queryParam("orderBy", "FEATURED_UNTIL_DATE ASC")
                .queryParam("limit", limit).queryParam("offset", offset).buildAndExpand(categorySchemeUrnWithoutPrefix, nestedId).toUriString();

        return getForObject(operationsEndpointUrl, Operations.class);
    }

    @Override
    public List<Resource> findOperationInstances(String operationId) {
        // @formatter:off
        String operationInstancesEndpointUrl = getOperationsApiUrl()
            .path(OPERATION_INSTANCES_URI_TEMPLATE)
            .queryParam("fields", "+description")
            .queryParam("limit", 1000)
            .buildAndExpand(operationId)
            .toUriString();
     // @formatter:on

        Instances instances = getForObject(operationInstancesEndpointUrl, Instances.class);
        return OperationsInternalRestMapper.listBaseToResourcesDto(instances.getInstances());
    }

    @Override
    public Instance findOperationInstance(String operationId, String instanceId) {
        org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Instance instance = getForObject(
                getOperationsApiUrl().path(OPERATION_INSTANCE_URI_TEMPLATE).buildAndExpand(operationId, instanceId).toUriString(),
                org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Instance.class);
        return OperationsInternalRestMapper.instanceToDto(instance);
    }

    private UriComponentsBuilder getOperationsApiUrl() {
        return UriComponentsBuilder.fromHttpUrl(metadataService.getOperationsInternalApi());
    }
    @Override
    public List<Resource> findOperationFamilies(String operationId) {
     // @formatter:off
        String operationFamiliesEndpointUrl = getOperationsApiUrl()
                .path(OPERATION_FAMILIES_URI_TEMPLATE)
                .queryParam("limit", 1000)
                .buildAndExpand(operationId)
                .toUriString();
     // @formatter:on

        Families families = getForObject(operationFamiliesEndpointUrl, Families.class);
        return OperationsInternalRestMapper.listBaseToResourcesDto(families.getFamilies());
    }

}
