package es.gobcan.istac.statistical.operations.external.service.impl;

import org.siemac.edatos.core.common.util.shared.UrnUtils;
import org.siemac.metamac.statistical_resources.rest.common.v1_0.domain.Collections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import es.gobcan.istac.statistical.operations.external.mapper.CategoryExternalRestMapper;
import es.gobcan.istac.statistical.operations.external.service.ApiRequestHelper;
import es.gobcan.istac.statistical.operations.external.service.MetadataService;
import es.gobcan.istac.statistical.operations.external.service.StatisticalResourcesService;

@Service
@ConditionalOnProperty(value = "application.installationType", havingValue = "EXTERNAL")
public class StatisticalResourcesExternalServiceImpl extends ApiRequestHelper implements StatisticalResourcesService {

    private static final String COLLECTIONS_URI_TEMPLATE = "/collections/{agencyId}";

    @Autowired
    private MetadataService     metadataService;

    @Override
    public Collections findCollectionsByOperation(String operationUrn) {
        UriComponentsBuilder collectionsEndpointUrlBuilder = getStatisticalResourcesApiUrl().path(COLLECTIONS_URI_TEMPLATE)
                                                                 .queryParam("query", "STATISTICAL_OPERATION_URN EQ '" + operationUrn + "'")
                                                                 .queryParam("fields", "+description");

        String[] categorySchemeUrnParts = UrnUtils.splitUrnStructure(metadataService.getDefaultCategorySchemeUrn());

        String collectionsEndpointUrl = collectionsEndpointUrlBuilder.buildAndExpand(categorySchemeUrnParts[0]).toUriString();

        return getForObject(collectionsEndpointUrl, Collections.class);
    }

    private UriComponentsBuilder getStatisticalResourcesApiUrl() {
        return UriComponentsBuilder.fromHttpUrl(metadataService.getStatisticalResourcesExternalApi());
    }
}
