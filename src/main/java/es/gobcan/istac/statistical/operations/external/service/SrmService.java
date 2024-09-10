package es.gobcan.istac.statistical.operations.external.service;

import es.gobcan.istac.statistical.operations.external.web.dto.Category;

import java.util.List;

public interface SrmService {

    List<Category> findCategoriesByCategoryScheme(String categorySchemeUrn);
}
