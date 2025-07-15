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
        private String navbarPathPropertyId;
        private String footerPathPropertyId;
        private String faviconPathPropertyId;
        private String operationsInternalApiPropertyId;
        private String operationsExternalApiPropertyId;
        private String operationsExternalApiKeyPropertyId;
        private String operationsExternalInternalApiKeyPropertyId;
        private String srmExternalApiPropertyId;
        private String srmInternalApiPropertyId;
        private String defaultCategorySchemeUrnPropertyId;

        private String internationalizationCookieId;

        public String getEndpoint() {
            return endpoint;
        }

        public void setEndpoint(String endpoint) {
            this.endpoint = endpoint;
        }

        public String getNavbarPathPropertyId() {
            return navbarPathPropertyId;
        }

        public void setNavbarPathPropertyId(String navbarPathPropertyId) {
            this.navbarPathPropertyId = navbarPathPropertyId;
        }

        public String getFooterPathPropertyId() {
            return footerPathPropertyId;
        }

        public void setFooterPathPropertyId(String footerPathPropertyId) {
            this.footerPathPropertyId = footerPathPropertyId;
        }

        public String getOperationsExternalApiPropertyId() {
            return operationsExternalApiPropertyId;
        }

        public void setOperationsExternalApiPropertyId(String operationsExternalApiPropertyId) {
            this.operationsExternalApiPropertyId = operationsExternalApiPropertyId;
        }

        public String getSrmExternalApiPropertyId() {
            return srmExternalApiPropertyId;
        }

        public void setSrmExternalApiPropertyId(String srmExternalApiPropertyId) {
            this.srmExternalApiPropertyId = srmExternalApiPropertyId;
        }

        public String getSrmInternalApiPropertyId() {
            return srmInternalApiPropertyId;
        }

        public void setSrmInternalApiPropertyId(String srmInternalApiPropertyId) {
            this.srmInternalApiPropertyId = srmInternalApiPropertyId;
        }

        public String getDefaultCategorySchemeUrnPropertyId() {
            return defaultCategorySchemeUrnPropertyId;
        }

        public void setDefaultCategorySchemeUrnPropertyId(String defaultCategorySchemeUrnPropertyId) {
            this.defaultCategorySchemeUrnPropertyId = defaultCategorySchemeUrnPropertyId;
        }

        public String getOperationsInternalApiPropertyId() {
            return operationsInternalApiPropertyId;
        }

        public void setOperationsInternalApiPropertyId(String operationsInternalApiPropertyId) {
            this.operationsInternalApiPropertyId = operationsInternalApiPropertyId;
        }

        public String getFaviconPathPropertyId() {
            return faviconPathPropertyId;
        }

        public void setFaviconPathPropertyId(String faviconPathPropertyId) {
            this.faviconPathPropertyId = faviconPathPropertyId;
        }

        public String getInternationalizationCookieId() {
            return internationalizationCookieId;
        }
        public void setInternationalizationCookieId(String internationalizationCookieId) {
            this.internationalizationCookieId = internationalizationCookieId;
        }

        public String getOperationsExternalApiKeyPropertyId() {
            return operationsExternalApiKeyPropertyId;
        }

        public void setOperationsExternalApiKeyPropertyId(String operationsExternalApiKeyPropertyId) {
            this.operationsExternalApiKeyPropertyId = operationsExternalApiKeyPropertyId;
        }

        public String getOperationsExternalInternalApiKeyPropertyId() {
            return operationsExternalInternalApiKeyPropertyId;
        }

        public void setOperationsExternalInternalApiKeyPropertyId(String operationsExternalInternalApiKeyPropertyId) {
            this.operationsExternalInternalApiKeyPropertyId = operationsExternalInternalApiKeyPropertyId;
        }
    }
}
