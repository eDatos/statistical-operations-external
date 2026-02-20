package es.gobcan.istac.statistical.operations.external.web.dto;

import org.siemac.metamac.rest.common.v1_0.domain.InternationalString;

public class StatisticalOperationUrl {

    private InternationalString name;
    private InternationalString url;

    public StatisticalOperationUrl(InternationalString name, InternationalString url) {
        this.name = name;
        this.url = url;
    }

    public InternationalString getName() {
        return name;
    }

    public void setName(InternationalString name) {
        this.name = name;
    }

    public InternationalString getUrl() {
        return url;
    }

    public void setUrl(InternationalString url) {
        this.url = url;
    }
}
