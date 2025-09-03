package es.gobcan.istac.statistical.operations.external.service;

import javax.annotation.PostConstruct;

import org.apache.commons.lang.StringUtils;
import org.siemac.edatos.core.common.constants.CoreCommonConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class StatisticalOperationsService {

    private final Logger    logger = LoggerFactory.getLogger(StatisticalOperationsService.class);
    // private final Logger logger = LoggerFactory.getLogger(StatisticalOperationsService.class);

    @Autowired
    private MetadataService configurationService;
    public String           apiKey;

    @PostConstruct
    public void init() {
        try {
            this.apiKey = configurationService.getOperationsApiKey();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected <T> T getForObject(String url, Class<T> responseType) {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        if (StringUtils.isNotBlank(apiKey)) {
            headers.set(CoreCommonConstants.API_KEY_PARAMETER, apiKey);
        }

        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);
        ResponseEntity<T> response = restTemplate.exchange(url, HttpMethod.GET, requestEntity, responseType);
        return response.getBody();
    }

}
