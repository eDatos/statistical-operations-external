package es.gobcan.istac.statistical.operations.external.service;

import es.gobcan.istac.statistical.operations.external.config.StatisticalOperationsConfigurationConstants.CategorySchemeOrder;

public interface MetadataService {

    String getNavbarUrl();
    String getFooterUrl();
    String getFaviconUrl();
    String getOperationsExternalApi();
    String getOperationsInternalApi();
    String getOperationsApi();
    String getSrmExternalApi();
    String getSrmInternalApi();
    String getStatisticalResourcesExternalApi();
    String getStatisticalResourcesInternalApi();
    String getDefaultCategorySchemeUrn();
    String getLanguageCookie();
    String getOperationsExternalApiKey();
    String getOperationsExternalInternalApiKey();
    String getOperationsApiKey();
    String getExternalUsersApiUrl();
    String getAppUrl();
    CategorySchemeOrder getCategorySchemeOrder();

}
