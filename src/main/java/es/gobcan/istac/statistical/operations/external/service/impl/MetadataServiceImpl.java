package es.gobcan.istac.statistical.operations.external.service.impl;

import static es.gobcan.istac.statistical.operations.external.config.ApplicationProperties.InstallationType.INTERNAL;

import java.lang.invoke.MethodHandles;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import es.gobcan.istac.statistical.operations.external.config.ApplicationProperties;
import es.gobcan.istac.statistical.operations.external.service.MetadataService;

@Service("metadataService")
public class MetadataServiceImpl implements MetadataService {

    private final Logger          log = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    @Autowired
    private ApplicationProperties applicationProperties;

    private String                operationsExternalApi;
    private String                operationsInternalApi;
    private String                srmExternalApi;
    private String                srmInternalApi;
    private String                defaultCategorySchemeUrn;
    private String                navbarUrl;
    private String                footerUrl;
    private String                faviconUrl;

    private UriComponentsBuilder  metadataEndpoint;

    @PostConstruct
    public void fetchMetadataValues() {
        metadataEndpoint = UriComponentsBuilder.fromHttpUrl(applicationProperties.getMetadata().getEndpoint()).path("/properties/{property-id}");
    }

    @Override
    public String getOperationsExternalApi() {
        if (operationsExternalApi == null) {
            operationsExternalApi = getPropertyById(applicationProperties.getMetadata().getOperationsExternalApiKey()) + "/v1.0/operations";
        }
        return operationsExternalApi;
    }

    @Override
    public String getOperationsInternalApi() {
        if (operationsInternalApi == null) {
            operationsInternalApi = getPropertyById(applicationProperties.getMetadata().getOperationsInternalApiKey()) + "/v1.0/operations";
        }
        return operationsInternalApi;
    }

    @Override
    public String getSrmExternalApi() {
        if (srmExternalApi == null) {
            srmExternalApi = getPropertyById(applicationProperties.getMetadata().getSrmExternalApiKey()) + "/v1.0";
        }
        return srmExternalApi;
    }

    @Override
    public String getSrmInternalApi() {
        if (srmInternalApi == null) {
            srmInternalApi = getPropertyById(applicationProperties.getMetadata().getSrmInternalApiKey()) + "/v1.0";
        }
        return srmInternalApi;
    }

    @Override
    public String getDefaultCategorySchemeUrn() {
        if (defaultCategorySchemeUrn == null) {
            defaultCategorySchemeUrn = getPropertyById(applicationProperties.getMetadata().getDefaultCategorySchemeUrnKey()); // TODO hay que añadir al UPGRADE un script que publique esta propiedad externamente, sino no es accesible aquí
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
            navbarUrl = getPropertyById(applicationProperties.getMetadata().getNavbarPathKey());
        }
        return navbarUrl;
    }

    @Override
    public String getFooterUrl() {
        if (footerUrl == null) {
            footerUrl = getPropertyById(applicationProperties.getMetadata().getFooterPathKey());
        }
        return footerUrl;
    }

    @Override
    public String getFaviconUrl() {
        if (faviconUrl == null) {
            faviconUrl = getPropertyById(applicationProperties.getMetadata().getFaviconPathKey());
        }
        return faviconUrl;
    }

    @Override
    public String getLanguageCookie() {
        return applicationProperties.getMetadata().getInternationalizationCookieId();
    }

    @Override
    public String getPropertyById(String propertyId) {
        log.debug("Getting value of metadata key: {}", propertyId);
        RestTemplate restTemplate = new RestTemplate();

        Map<String, String> res = restTemplate.getForObject(metadataEndpoint.buildAndExpand(propertyId).toUriString(), Map.class);
        return res.get("value");
    }
}
