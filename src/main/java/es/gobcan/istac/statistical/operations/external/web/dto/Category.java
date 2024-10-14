package es.gobcan.istac.statistical.operations.external.web.dto;

import org.siemac.metamac.rest.common.v1_0.domain.InternationalString;

public class Category {

    private InternationalString name;
    private String nestedId;
    private CategoryElement categoryElement;

    public InternationalString getName() {
        return name;
    }

    public void setName(InternationalString name) {
        this.name = name;
    }

    public String getNestedId() {
        return nestedId;
    }

    public void setNestedId(String nestedId) {
        this.nestedId = nestedId;
    }

    public CategoryElement getCategoryElement() {
        return categoryElement;
    }

    public void setCategoryElement(CategoryElement categoryElement) {
        this.categoryElement = categoryElement;
    }
}
