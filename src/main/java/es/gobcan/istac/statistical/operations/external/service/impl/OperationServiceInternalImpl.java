package es.gobcan.istac.statistical.operations.external.service.impl;

import java.lang.invoke.MethodHandles;
import java.util.List;

import org.siemac.edatos.core.common.util.shared.UrnUtils;
import org.siemac.metamac.rest.common.v1_0.domain.Resource;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Instances;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Operations;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import es.gobcan.istac.statistical.operations.external.mapper.OperationsInternalRestMapper;
import es.gobcan.istac.statistical.operations.external.service.MetadataService;
import es.gobcan.istac.statistical.operations.external.service.OperationService;
import es.gobcan.istac.statistical.operations.external.web.dto.Instance;
import es.gobcan.istac.statistical.operations.external.web.dto.Operation;

@Service
@ConditionalOnProperty(value = "application.installationType", havingValue = "INTERNAL")
public class OperationServiceInternalImpl implements OperationService {

    private static final String   QUERY_TEMPLATE_SUBJECT_AREA          = "query=SUBJECT_AREA_URN EQ \"urn:sdmx:org.sdmx.infomodel.categoryscheme.Category={categorySchemePrefix}.{nestedId}\"";
    private static final String   QUERY_TEMPLATE_SUBJECT_AREA_CHILDREN = "query=SUBJECT_AREA_URN LIKE \"urn:sdmx:org.sdmx.infomodel.categoryscheme.Category={categorySchemePrefix}.{nestedId}.\"";
    private static final String   OPERATION_ID_URI_TEMPLATE            = "/{operation-id}";
    private static final String   OPERATION_INSTANCES_URI_TEMPLATE     = OPERATION_ID_URI_TEMPLATE + "/instances";
    private static final String   OPERATION_INSTANCE_URI_TEMPLATE      = OPERATION_INSTANCES_URI_TEMPLATE + "/{instance-id}";

    private final Logger          log                              = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private MetadataService       metadataService;

    @Override
    public Operation findOperation(String operationId) {
        RestTemplate restTemplate = new RestTemplate();
        org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Operation operation = restTemplate.getForObject(
                getOperationsApiUrl().path(OPERATION_ID_URI_TEMPLATE).buildAndExpand(operationId).toUriString(), org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Operation.class);
        return OperationsInternalRestMapper.operationToDto(operation);
    }

    @Override
    public List<Resource> findBySubjectArea(String nestedId, String categorySchemeUrn) {
        log.debug("Find operations by subject area: {}", nestedId);

        String categorySchemeUrnWithoutPrefix = UrnUtils.removePrefix(categorySchemeUrn);

        RestTemplate restTemplate = new RestTemplate();
        Operations operations;
        try {
            operations = restTemplate.getForObject(
                getOperationsApiUrl().query(QUERY_TEMPLATE_SUBJECT_AREA).buildAndExpand(categorySchemeUrnWithoutPrefix, nestedId).toUriString(), Operations.class);
        } catch (HttpServerErrorException httpServerErrorException) {
            operations = new Operations();
        }
        return OperationsInternalRestMapper.listBaseToResourcesDto(operations.getOperations());
    }

    @Override
    public List<Resource> findBySubjectAreaAndChildren(String nestedId, String categorySchemeUrn) {
        log.debug("Find operations by subject area or descendants of that subject area: {}", nestedId);

        String categorySchemeUrnWithoutPrefix = UrnUtils.removePrefix(categorySchemeUrn);

        RestTemplate restTemplate = new RestTemplate();
        Operations operations;
        try {
            operations = restTemplate.getForObject(
                getOperationsApiUrl().query(QUERY_TEMPLATE_SUBJECT_AREA_CHILDREN).buildAndExpand(categorySchemeUrnWithoutPrefix, nestedId).toUriString(), Operations.class);
        } catch (HttpServerErrorException httpServerErrorException) {
            operations = new Operations();
        }

        List<Resource> operationsBySubjectAreaAndChildren = findBySubjectArea(nestedId, categorySchemeUrn);
        operationsBySubjectAreaAndChildren.addAll(OperationsInternalRestMapper.listBaseToResourcesDto(operations.getOperations()));
        return operationsBySubjectAreaAndChildren;
    }

    @Override
    public List<Resource> findOperationInstances(String operationId) {
        RestTemplate restTemplate = new RestTemplate();
        Instances instances = restTemplate.getForObject(getOperationsApiUrl().path(OPERATION_INSTANCES_URI_TEMPLATE).buildAndExpand(operationId).toUriString(), Instances.class);
        return OperationsInternalRestMapper.listBaseToResourcesDto(instances.getInstances());
    }

    @Override
    public Instance findOperationInstance(String operationId, String instanceId) {
        RestTemplate restTemplate = new RestTemplate();
        org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Instance instance = restTemplate.getForObject(
                getOperationsApiUrl().path(OPERATION_INSTANCE_URI_TEMPLATE).buildAndExpand(operationId, instanceId).toUriString(),
                org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Instance.class);
        return OperationsInternalRestMapper.instanceToDto(instance);
    }

    private UriComponentsBuilder getOperationsApiUrl() {
        return UriComponentsBuilder.fromHttpUrl(metadataService.getOperationsInternalApi());
    }

}
