package es.gobcan.istac.statistical.operations.external.service;

import es.gobcan.istac.statistical.operations.external.web.dto.Instance;
import es.gobcan.istac.statistical.operations.external.web.dto.Operation;

public interface HtmlService {

    public String getHeaderHtml();

    public String getFooterHtml();

    public String getMetaKeywords(Operation operation);

    public String getMetaKeywords(Instance instance);
}
