package es.gobcan.istac.statistical.operations.external.service;

import java.util.List;

import org.siemac.metamac.rest.common.v1_0.domain.Resource;

import es.gobcan.istac.statistical.operations.external.web.dto.Instance;
import es.gobcan.istac.statistical.operations.external.web.dto.Operation;
import es.gobcan.istac.statistical.operations.external.web.dto.PagedResult;

public interface OperationService {

    Operation findOperation(String operationId);

    PagedResult<Resource> findBySubjectAreaAndChildren(String nestedId, String categorySchemeUrn, Boolean featured, Boolean newness, int page, int size);

    List<Resource> findOperationInstances(String operationId);

    List<Resource> findOperationFamilies(String operationId);

    Instance findOperationInstance(String operationId, String instanceId);
}
