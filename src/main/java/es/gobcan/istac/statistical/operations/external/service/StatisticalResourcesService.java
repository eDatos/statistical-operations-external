package es.gobcan.istac.statistical.operations.external.service;


import org.siemac.metamac.statistical_resources.rest.common.v1_0.domain.Collections;

public interface StatisticalResourcesService {
 Collections findCollectionsByOperation(String operationUrn);

}
