package es.gobcan.istac.statistical.operations.external.web.dto;

import java.util.ArrayList;
import java.util.List;

import org.siemac.metamac.rest.common.v1_0.domain.InternationalString;

public class Contact {

    private String id;
    private InternationalString name;
    private InternationalString organisationUnit;
    private InternationalString responsibility;
    private List<String> telephones;
    private List<String> faxes;
    private List<String> urls;
    private List<String> emails;

    public Contact() {
        this.telephones = new ArrayList<>();
        this.faxes = new ArrayList<>();
        this.urls = new ArrayList<>();
        this.emails = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public InternationalString getName() {
        return name;
    }

    public void setName(InternationalString name) {
        this.name = name;
    }

    public InternationalString getOrganisationUnit() {
        return organisationUnit;
    }

    public void setOrganisationUnit(InternationalString organisationUnit) {
        this.organisationUnit = organisationUnit;
    }

    public InternationalString getResponsibility() {
        return responsibility;
    }

    public void setResponsibility(InternationalString responsibility) {
        this.responsibility = responsibility;
    }

    public List<String> getTelephones() {
        return telephones;
    }

    public void setTelephones(List<String> telephones) {
        this.telephones = telephones;
    }

    public List<String> getFaxes() {
        return faxes;
    }

    public void setFaxes(List<String> faxes) {
        this.faxes = faxes;
    }

    public List<String> getUrls() {
        return urls;
    }

    public void setUrls(List<String> urls) {
        this.urls = urls;
    }

    public List<String> getEmails() {
        return emails;
    }

    public void setEmails(List<String> emails) {
        this.emails = emails;
    }
}
