package es.gobcan.istac.statistical.operations.external.service;

import org.siemac.edatos.core.common.conf.ConfigurationService;

public interface StatisticalOperationsConfigurationService extends ConfigurationService {

    public String retrieveStatisticalOperationsExternalApiKey();

    public String retrieveStatisticalOperationsExternalInternalApiKey();
}
