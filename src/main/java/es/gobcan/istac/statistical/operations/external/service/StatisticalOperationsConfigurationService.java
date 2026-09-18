package es.gobcan.istac.statistical.operations.external.service;

import org.siemac.edatos.core.common.conf.ConfigurationService;

import es.gobcan.istac.statistical.operations.external.config.StatisticalOperationsConfigurationConstants.CategorySchemeOrder;

public interface StatisticalOperationsConfigurationService extends ConfigurationService {

    public String retrieveStatisticalOperationsExternalApiKey();

    public String retrieveStatisticalOperationsExternalInternalApiKey();

    public CategorySchemeOrder retrieveCategorySchemeOrder();
}
