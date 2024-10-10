package es.gobcan.istac.statistical.operations.external.mapper;

import es.gobcan.istac.statistical.operations.external.web.dto.Category;
import es.gobcan.istac.statistical.operations.external.web.dto.CategoryElement;
import org.siemac.metamac.rest.common.v1_0.domain.ResourceLink;
import org.siemac.metamac.rest.structural_resources.v1_0.domain.CategoryElementResource;
import org.siemac.metamac.rest.structural_resources.v1_0.domain.CategoryResource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CategoryExternalRestMapper {

    public static List<Category> categoryResourceListToDto(List<CategoryResource> categoryResourceList) {
        if (categoryResourceList == null) {
            return new ArrayList<>();
        }

        return categoryResourceList.stream()
            .map(CategoryExternalRestMapper::categoryResourceToDto)
            .collect(Collectors.toList());
    }

    public static Category categoryResourceToDto(CategoryResource categoryResource) {
        if (categoryResource == null) {
            return null;
        }

        Category categoryDto = new Category();
        categoryDto.setName(categoryResource.getName());
        categoryDto.setNestedId(categoryResource.getNestedId());
        categoryDto.setCategoryElement(categoryElementToDto(categoryResource.getCategoryElement()));
        return categoryDto;
    }

    public static CategoryElement categoryElementToDto(CategoryElementResource categoryElementResource) {
        if (categoryElementResource == null) {
            return null;
        }

        CategoryElement categoryElementDto = new CategoryElement();
        categoryElementDto.setLogoLink(logoLinkToDto(categoryElementResource.getLogoLink()));
        return categoryElementDto;
    }

    public static String logoLinkToDto(ResourceLink logoLink) {
        if (logoLink == null) {
            return null;
        }

        return logoLink.getHref();
    }
}
