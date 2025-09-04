package es.gobcan.istac.statistical.operations.external.service.impl;

import static es.gobcan.istac.statistical.operations.external.config.ApplicationProperties.InstallationType.INTERNAL;

import java.lang.invoke.MethodHandles;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import es.gobcan.istac.statistical.operations.external.config.ApplicationProperties;
import es.gobcan.istac.statistical.operations.external.service.MetadataService;
import es.gobcan.istac.statistical.operations.external.service.StatisticalOperationsConfigurationService;
import es.gobcan.istac.statistical.operations.external.service.StatisticalOperationsService;

@Service("metadataService")
public class MetadataServiceImpl extends StatisticalOperationsService implements MetadataService {

    private final Logger                              log = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    @Autowired
    private ApplicationProperties                     applicationProperties;
    @Autowired
    private StatisticalOperationsConfigurationService configurationService;

    private String                                    operationsExternalApi;
    private String                                    operationsInternalApi;
    private String                                    srmExternalApi;
    private String                                    srmInternalApi;
    private String                                    defaultCategorySchemeUrn;
    private String                                    navbarUrl;
    private String                                    footerUrl;
    private String                                    faviconUrl;
    private String                                    operationsExternalApiKey;
    private String                                    operationsExternalInternalApiKey;

    private UriComponentsBuilder                      metadataEndpoint;

    @PostConstruct
    public void fetchMetadataValues() {
        metadataEndpoint = UriComponentsBuilder.fromHttpUrl(applicationProperties.getMetadata().getEndpoint()).path("/properties/{property-id}");
    }

    @Override
    public String getOperationsExternalApi() {
        if (operationsExternalApi == null) {
            operationsExternalApi = getPropertyById(applicationProperties.getMetadata().getOperationsExternalApiPropertyId()) + "/v1.0/operations";
        }
        return operationsExternalApi;
    }

    @Override
    public String getOperationsInternalApi() {
        if (operationsInternalApi == null) {
            operationsInternalApi = getPropertyById(applicationProperties.getMetadata().getOperationsInternalApiPropertyId()) + "/v1.0/operations";
        }
        return operationsInternalApi;
    }

    @Override
    public String getSrmExternalApi() {
        if (srmExternalApi == null) {
            srmExternalApi = getPropertyById(applicationProperties.getMetadata().getSrmExternalApiPropertyId()) + "/v1.0";
        }
        return srmExternalApi;
    }

    @Override
    public String getSrmInternalApi() {
        if (srmInternalApi == null) {
            srmInternalApi = getPropertyById(applicationProperties.getMetadata().getSrmInternalApiPropertyId()) + "/v1.0";
        }
        return srmInternalApi;
    }

    @Override
    public String getDefaultCategorySchemeUrn() {
        if (defaultCategorySchemeUrn == null) {
            defaultCategorySchemeUrn = getPropertyById(applicationProperties.getMetadata().getDefaultCategorySchemeUrnPropertyId());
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
            navbarUrl = getPropertyById(applicationProperties.getMetadata().getNavbarPathPropertyId());
        }
        return navbarUrl;
    }

    @Override
    public String getFooterUrl() {
        if (footerUrl == null) {
            footerUrl = getPropertyById(applicationProperties.getMetadata().getFooterPathPropertyId());
        }
        return footerUrl;
    }

    @Override
    public String getFaviconUrl() {
        if (faviconUrl == null) {
            faviconUrl = getPropertyById(applicationProperties.getMetadata().getFaviconPathPropertyId());
        }
        return faviconUrl;
    }

    @Override
    public String getLanguageCookie() {
        return applicationProperties.getMetadata().getInternationalizationCookieId();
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
    public String getPropertyById(String propertyId) {
        log.debug("Getting value of metadata key: {}", propertyId);

        Map<String, String> res = getForObject(metadataEndpoint.buildAndExpand(propertyId).toUriString(), Map.class);
        return res.get("value");
    }
}
