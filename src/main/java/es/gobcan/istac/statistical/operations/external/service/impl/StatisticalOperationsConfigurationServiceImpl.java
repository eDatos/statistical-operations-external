package es.gobcan.istac.statistical.operations.external.service.impl;

import org.siemac.edatos.core.common.conf.ConfigurationServiceImpl;
import org.springframework.stereotype.Service;

import es.gobcan.istac.statistical.operations.external.config.StatisticalOperationsConfigurationConstants;
import es.gobcan.istac.statistical.operations.external.config.StatisticalOperationsConfigurationConstants.CategorySchemeOrder;
import es.gobcan.istac.statistical.operations.external.service.StatisticalOperationsConfigurationService;

@Service
public class StatisticalOperationsConfigurationServiceImpl extends ConfigurationServiceImpl implements StatisticalOperationsConfigurationService {

    @Override
    public String retrieveStatisticalOperationsExternalApiKey() {
        return retrieveProperty(StatisticalOperationsConfigurationConstants.STATISTICAL_OPERATIONS_EXTERNAL_REST_API_KEY);
    }

    @Override
    public String retrieveStatisticalOperationsExternalInternalApiKey() {
        return retrieveProperty(StatisticalOperationsConfigurationConstants.STATISTICAL_OPERATIONS_EXTERNAL_REST_INTERNAL_API_KEY);
    }

    @Override
    public CategorySchemeOrder retrieveCategorySchemeOrder() {
        String value = retrieveProperty(StatisticalOperationsConfigurationConstants.STATISTICAL_OPERATIONS_EXTERNAL_CATEGORY_SCHEME_ORDER);
        return CategorySchemeOrder.valueOf(value);
    }

}
