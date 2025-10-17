package es.gobcan.istac.statistical.operations.external.web.dto;

public enum EdatosMigrationStatus {

    NOT_STARTED, IN_PROGRESS, COMPLETE;

    public String value() {
        return name();
    }

    public static EdatosMigrationStatus fromValue(String v) {
        return valueOf(v);
    }

}
