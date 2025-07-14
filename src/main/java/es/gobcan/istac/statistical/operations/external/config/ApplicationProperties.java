package es.gobcan.istac.statistical.operations.external.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Properties are configured in the application.yml file.
 */
@Component("applicationProperties")
@ConfigurationProperties(prefix = "application", ignoreUnknownFields = false)
public class ApplicationProperties {

    public enum InstallationType {
        INTERNAL, EXTERNAL
    }

    private final Metadata          metadata          = new Metadata();
    private InstallationType        installationType  = null;

    public Metadata getMetadata() {
        return metadata;
    }

    public InstallationType getInstallationType() {
        return installationType;
    }

    public void setInstallationType(InstallationType installationType) {
        this.installationType = installationType;
    }

    public static class Metadata {

        private String endpoint;
        private String navbarPathKey;
        private String footerPathKey;
        private String faviconPathKey;
        private String operationsInternalApiUrl;
        private String operationsExternalApiUrl;
        private String operationsExternalApiKey;
        private String operationsExternalInternalApiKey;
        private String srmExternalApiKey;
        private String srmInternalApiKey;
        private String defaultCategorySchemeUrnKey;

        private String internationalizationCookieId;

        public String getEndpoint() {
            return endpoint;
        }

        public void setEndpoint(String endpoint) {
            this.endpoint = endpoint;
        }

        public String getNavbarPathKey() {
            return navbarPathKey;
        }

        public void setNavbarPathKey(String navbarPathKey) {
            this.navbarPathKey = navbarPathKey;
        }

        public String getFooterPathKey() {
            return footerPathKey;
        }

        public void setFooterPathKey(String footerPathKey) {
            this.footerPathKey = footerPathKey;
        }

        public String getOperationsExternalApiUrl() {
            return operationsExternalApiUrl;
        }

        public void setOperationsExternalApiUrl(String operationsExternalApiUrl) {
            this.operationsExternalApiUrl = operationsExternalApiUrl;
        }

        public String getSrmExternalApiKey() {
            return srmExternalApiKey;
        }

        public void setSrmExternalApiKey(String srmExternalApiKey) {
            this.srmExternalApiKey = srmExternalApiKey;
        }

        public String getSrmInternalApiKey() {
            return srmInternalApiKey;
        }

        public void setSrmInternalApiKey(String srmInternalApiKey) {
            this.srmInternalApiKey = srmInternalApiKey;
        }

        public String getDefaultCategorySchemeUrnKey() {
            return defaultCategorySchemeUrnKey;
        }

        public void setDefaultCategorySchemeUrnKey(String defaultCategorySchemeUrnKey) {
            this.defaultCategorySchemeUrnKey = defaultCategorySchemeUrnKey;
        }

        public String getOperationsInternalApiUrl() {
            return operationsInternalApiUrl;
        }

        public void setOperationsInternalApiUrl(String operationsInternalApiUrl) {
            this.operationsInternalApiUrl = operationsInternalApiUrl;
        }

        public String getFaviconPathKey() {
            return faviconPathKey;
        }

        public void setFaviconPathKey(String faviconPathKey) {
            this.faviconPathKey = faviconPathKey;
        }

        public String getInternationalizationCookieId() {
            return internationalizationCookieId;
        }
        public void setInternationalizationCookieId(String internationalizationCookieId) {
            this.internationalizationCookieId = internationalizationCookieId;
        }
    }
}
