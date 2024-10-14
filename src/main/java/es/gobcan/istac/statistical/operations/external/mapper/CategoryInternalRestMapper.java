package es.gobcan.istac.statistical.operations.external.mapper;

import es.gobcan.istac.statistical.operations.external.web.dto.Category;
import es.gobcan.istac.statistical.operations.external.web.dto.CategoryElement;
import org.siemac.metamac.rest.common.v1_0.domain.ResourceLink;
import org.siemac.metamac.rest.structural_resources_internal.v1_0.domain.CategoryElementResourceInternal;
import org.siemac.metamac.rest.structural_resources_internal.v1_0.domain.CategoryResourceInternal;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CategoryInternalRestMapper {

    public static List<Category> categoryResourceListToDto(List<CategoryResourceInternal> categoryResourceInternalList) {
        if (categoryResourceInternalList == null) {
            return new ArrayList<>();
        }

        return categoryResourceInternalList.stream()
            .map(CategoryInternalRestMapper::categoryResourceToDto)
            .collect(Collectors.toList());
    }

    public static Category categoryResourceToDto(CategoryResourceInternal categoryResourceInternal) {
        if (categoryResourceInternal == null) {
            return null;
        }

        Category categoryDto = new Category();
        categoryDto.setName(categoryResourceInternal.getName());
        categoryDto.setNestedId(categoryResourceInternal.getNestedId());
        categoryDto.setCategoryElement(categoryElementToDto(categoryResourceInternal.getCategoryElement()));
        return categoryDto;
    }

    public static CategoryElement categoryElementToDto(CategoryElementResourceInternal categoryElementResourceInternal) {
        if (categoryElementResourceInternal == null) {
            return null;
        }

        CategoryElement categoryElementDto = new CategoryElement();
        categoryElementDto.setLogoLink(logoLinkToDto(categoryElementResourceInternal.getLogoLink()));
        return categoryElementDto;
    }

    public static String logoLinkToDto(ResourceLink logoLink) {
        if (logoLink == null) {
            return null;
        }

        return logoLink.getHref();
    }
}
