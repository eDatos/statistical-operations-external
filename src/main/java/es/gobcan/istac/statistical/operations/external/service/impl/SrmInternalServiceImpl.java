package es.gobcan.istac.statistical.operations.external.service.impl;

import es.gobcan.istac.statistical.operations.external.mapper.CategoryInternalRestMapper;
import es.gobcan.istac.statistical.operations.external.service.MetadataService;
import es.gobcan.istac.statistical.operations.external.service.SrmService;
import es.gobcan.istac.statistical.operations.external.web.dto.Category;
import org.siemac.edatos.core.common.util.shared.UrnUtils;
import org.siemac.metamac.rest.structural_resources_internal.v1_0.domain.Categories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Service
@ConditionalOnProperty(value = "application.installationType", havingValue = "INTERNAL")
public class SrmInternalServiceImpl implements SrmService {

    private static final String CATEGORY_SCHEME_URI_TEMPLATE = "/categoryschemes/{agencyId}/{resourceId}/{version}/categories";

    @Autowired
    private MetadataService metadataService;

    @Override
    public List<Category> findVisibleCategoriesByCategoryScheme(String categorySchemeUrn) {
        return findCategoriesByCategoryScheme(categorySchemeUrn, true);
    }

    @Override
    public List<Category> findCategoriesByCategoryScheme(String categorySchemeUrn) {
        return findCategoriesByCategoryScheme(categorySchemeUrn, false);
    }

    private List<Category> findCategoriesByCategoryScheme(String categorySchemeUrn, boolean onlyVisible) {
        UriComponentsBuilder categoriesEndpointUrlBuilder = getSrmApiUrl().path(CATEGORY_SCHEME_URI_TEMPLATE)
            .queryParam("fields", "+categoryElement")
            .queryParam("limit", 1000);
        if (onlyVisible) {
            categoriesEndpointUrlBuilder.queryParam("query", "CATEGORY_ELEMENT_VISIBLE EQ \"TRUE\"");
        }

        String[] categorySchemeUrnParts = UrnUtils.splitUrnStructure(categorySchemeUrn);
        String categoriesEndpointUrl = categoriesEndpointUrlBuilder
            .buildAndExpand(categorySchemeUrnParts[0], categorySchemeUrnParts[1], categorySchemeUrnParts[2])
            .toUriString();

        RestTemplate restTemplate = new RestTemplate();
        Categories categories = restTemplate.getForObject(categoriesEndpointUrl, Categories.class);

        return CategoryInternalRestMapper.categoryResourceListToDto(categories.getCategories());
    }

    private UriComponentsBuilder getSrmApiUrl() {
        return UriComponentsBuilder.fromHttpUrl(metadataService.getSrmInternalApi());
    }
}
