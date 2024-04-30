package es.gobcan.istac.statistical.operations.external.web.dto;

public enum Status {

    PLANNING, DESIGN, PRODUCTION, OUT_OF_PRINT;

    public String value() {
        return name();
    }

    public static Status fromValue(String v) {
        return valueOf(v);
    }

}