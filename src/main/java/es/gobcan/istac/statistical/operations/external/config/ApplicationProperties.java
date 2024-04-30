package es.gobcan.istac.statistical.operations.external.config;

import java.util.ArrayList;
import java.util.List;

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
    private final CategoriesSchemes categoriesSchemes = new CategoriesSchemes();
    private InstallationType        installationType  = null;

    public Metadata getMetadata() {
        return metadata;
    }

    public CategoriesSchemes getCategoriesSchemes() {
        return categoriesSchemes;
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
        private String operationsInternalApiKey;
        private String operationsExternalApiKey;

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

        public String getOperationsExternalApiKey() {
            return operationsExternalApiKey;
        }

        public void setOperationsExternalApiKey(String operationsExternalApiKey) {
            this.operationsExternalApiKey = operationsExternalApiKey;
        }

        public String getOperationsInternalApiKey() {
            return operationsInternalApiKey;
        }

        public void setOperationsInternalApiKey(String operationsInternalApiKey) {
            this.operationsInternalApiKey = operationsInternalApiKey;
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

    public static class CategoriesSchemes {

        private String         schemePrefix;
        private List<Category> categories = new ArrayList<>();

        public String getSchemePrefix() {
            return schemePrefix;
        }

        public void setSchemePrefix(String schemePrefix) {
            this.schemePrefix = schemePrefix;
        }

        public List<Category> getCategories() {
            return categories;
        }

        public static class Category {

            private String key;
            private String nestedId;
            private String color;

            public String getKey() {
                return key;
            }

            public void setKey(String key) {
                this.key = key;
            }

            public String getNestedId() {
                return nestedId;
            }

            public void setNestedId(String nestedId) {
                this.nestedId = nestedId;
            }

            public String getColor() {
                return color;
            }

            public void setColor(String color) {
                this.color = color;
            }

        }
    }
}
