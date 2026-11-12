package es.gobcan.istac.statistical.operations.external.service.impl;

import static es.gobcan.istac.statistical.operations.external.config.ApplicationProperties.InstallationType.INTERNAL;

import java.lang.invoke.MethodHandles;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.gobcan.istac.statistical.operations.external.config.ApplicationProperties;
import es.gobcan.istac.statistical.operations.external.config.StatisticalOperationsConfigurationConstants.CategorySchemeOrder;
import es.gobcan.istac.statistical.operations.external.service.ApiRequestHelper;
import es.gobcan.istac.statistical.operations.external.service.MetadataService;
import es.gobcan.istac.statistical.operations.external.service.StatisticalOperationsConfigurationService;

@Service("metadataService")
public class MetadataServiceImpl extends ApiRequestHelper implements MetadataService {

    private final Logger                              log = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    @Autowired
    private ApplicationProperties                     applicationProperties;
    @Autowired
    private StatisticalOperationsConfigurationService configurationService;

    private String                                    operationsExternalApi;
    private String                                    operationsInternalApi;
    private String                                    srmExternalApi;
    private String                                    srmInternalApi;
    private String                                    statisticalResourcesExternalApi;
    private String                                    statisticalResourcesInternalApi;
    private String                                    defaultCategorySchemeUrn;
    private String                                    navbarUrl;
    private String                                    footerUrl;
    private String                                    faviconUrl;
    private String                                    operationsExternalApiKey;
    private String                                    operationsExternalInternalApiKey;
    private String                                    externalUsersApiUrl;
    private String                                    appUrl;
    private CategorySchemeOrder                       categorySchemeOrder;

    @Override
    public String getOperationsExternalApi() {
        if (operationsExternalApi == null) {
            operationsExternalApi = configurationService.retrieveStatisticalOperationsExternalApiUrlBase() + "/v1.0/operations";
        }
        return operationsExternalApi;
    }

    @Override
    public String getOperationsInternalApi() {
        if (operationsInternalApi == null) {
            operationsInternalApi = configurationService.retrieveStatisticalOperationsInternalApiUrlBase() + "/v1.0/operations";
        }
        return operationsInternalApi;
    }

    @Override
    public String getSrmExternalApi() {
        if (srmExternalApi == null) {
            srmExternalApi = configurationService.retrieveSrmExternalApiUrlBase() + "/v1.0";
        }
        return srmExternalApi;
    }

    @Override
    public String getSrmInternalApi() {
        if (srmInternalApi == null) {
            srmInternalApi = configurationService.retrieveSrmInternalApiUrlBase() + "/v1.0";
        }
        return srmInternalApi;
    }

    @Override
    public String getStatisticalResourcesExternalApi() {
        if (statisticalResourcesExternalApi == null) {
            statisticalResourcesExternalApi = configurationService.retrieveStatisticalResourcesExternalApiUrlBase() + "/v1.0";
        }
        return statisticalResourcesExternalApi;
    }

    @Override
    public String getStatisticalResourcesInternalApi() {
        if (statisticalResourcesInternalApi == null) {
            statisticalResourcesInternalApi = configurationService.retrieveStatisticalResourcesInternalApiUrlBase() + "/v1.0";
        }
        return statisticalResourcesInternalApi;
    }

    @Override
    public String getDefaultCategorySchemeUrn() {
        if (defaultCategorySchemeUrn == null) {
            defaultCategorySchemeUrn = configurationService.retrieveDefaultCategoryScheme();
        }
        return defaultCategorySchemeUrn;
    }

    @Override
    public String getOperationsApi() {
        if (INTERNAL.equals(applicationProperties.getInstallationType())) {
            return getOperationsInternalApi();
        } else {
            return getOperationsExternalApi();
        }
    }

    @Override
    public String getNavbarUrl() {
        if (navbarUrl == null) {
            navbarUrl = configurationService.retrieveAppStyleHeaderUrl();
        }
        return navbarUrl;
    }

    @Override
    public String getFooterUrl() {
        if (footerUrl == null) {
            footerUrl = configurationService.retrieveAppStyleFooterUrl();
        }
        return footerUrl;
    }

    @Override
    public String getFaviconUrl() {
        if (faviconUrl == null) {
            faviconUrl = configurationService.retrieveAppStyleFaviconUrl();
        }
        return faviconUrl;
    }

    @Override
    public String getLanguageCookie() {
        return configurationService.retrieveInternationalizationCookieId();
    }

    @Override
    public String getOperationsExternalApiKey() {
        if (operationsExternalApiKey == null) {
            return configurationService.retrieveStatisticalOperationsExternalApiKey();
        }
        return operationsExternalApiKey;
    }

    @Override
    public String getOperationsExternalInternalApiKey() {
        if (operationsExternalInternalApiKey == null) {
            return configurationService.retrieveStatisticalOperationsExternalInternalApiKey();
        }
        return operationsExternalInternalApiKey;
    }

    @Override
    public String getOperationsApiKey() {
        if (INTERNAL.equals(applicationProperties.getInstallationType())) {
            return getOperationsExternalInternalApiKey();
        } else {
            return getOperationsExternalApiKey();
        }
    }

    @Override
    public CategorySchemeOrder getCategorySchemeOrder() {
        if (categorySchemeOrder == null) {
            categorySchemeOrder = configurationService.retrieveCategorySchemeOrder();
        }
        return categorySchemeOrder;
    }

    @Override
    public String getAppUrl() {
        if (appUrl == null) {
            appUrl = configurationService.retrieveStatisticalOperationsExternalWebApplicationUrlBase();
        }
        return appUrl;
    }

    @Override
    public String getExternalUsersApiUrl() {
        try {
            if (externalUsersApiUrl == null) {
                return configurationService.retrieveExternalUsersExternalApiUrlBase();
            }
            return externalUsersApiUrl;
        } catch (Exception e) {
            log.debug("Error retrieving application OPTIONAL External Users Api Url", e);
            return null;
        }
    }

}
