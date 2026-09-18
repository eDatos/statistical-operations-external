package es.gobcan.istac.statistical.operations.external.config;

import org.siemac.edatos.core.common.constants.shared.ConfigurationConstants;

public class StatisticalOperationsConfigurationConstants extends ConfigurationConstants {

    // API KEYS
    public static final String STATISTICAL_OPERATIONS_EXTERNAL_REST_API_KEY          = "statistical_operations_external.rest.api_key";
    public static final String STATISTICAL_OPERATIONS_EXTERNAL_REST_INTERNAL_API_KEY = "statistical_operations_external.rest.internal.api_key";

    // CATEGORY SCHEME ORDER
    public static final String STATISTICAL_OPERATIONS_EXTERNAL_CATEGORY_SCHEME_ORDER = "statistical_operations_external.category_scheme.order";

    public enum CategorySchemeOrder {
        NAME, CODE
    }
}
