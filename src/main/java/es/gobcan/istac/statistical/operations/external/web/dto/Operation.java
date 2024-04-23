package es.gobcan.istac.statistical.operations.external.web.dto;

import java.util.Date;
import java.util.List;

import org.siemac.metamac.rest.common.v1_0.domain.InternationalString;
import org.siemac.metamac.rest.common.v1_0.domain.Item;
import org.siemac.metamac.rest.common.v1_0.domain.Resource;

public class Operation {

    protected String                    id;
    protected String                    urn;
    // protected ResourceLink selfLink;
    // protected ResourceLink parentLink;
    // protected ChildLinks childLinks;
    // protected String managementAppLink;
    protected InternationalString       name;
    protected InternationalString       acronym;
    protected Resource                  subjectArea;
    protected List<Resource>            secondarySubjectAreas;
    protected InternationalString       objective;
    protected InternationalString       description;
    protected Item                      statisticalOperationType;
    protected Item                      officialityType;
    protected Boolean                   indicatorSystem;
    protected List<Resource>            producers;
    protected List<Resource>            regionalResponsibles;
    protected List<Resource>            regionalContributors;
    // protected Date createdDate;
    protected Date                      internalInventoryDate;
    protected Boolean                   currentlyActive;
    protected Status                    status;
    // protected ProcStatus procStatus;
    protected List<Resource>            publishers;
    protected InternationalString       relPolUsAc;
    protected Boolean                   releaseCalendar;
    protected String                    releaseCalendarAccess;
    protected List<Resource>            updateFrequencies;
    protected Resource                  currentInternalInstance;
    protected Resource                  currentInstance;
    protected Date                      inventoryDate;
    protected InternationalString       revPolicy;
    protected InternationalString       revPractice;
    protected Resource                  contact;
    protected List<InternationalString> legalActs;
    protected List<InternationalString> dataSharings;
    protected InternationalString       confidentialityPolicy;
    protected InternationalString       confidentialityDataTreatment;
    // protected InternationalString comment;
    protected InternationalString       notes;
    // protected String technicianInCharge;
    // protected String assistantTechnician;
    protected InternationalString       genderPerspective;
    // protected String kind;

    public String getId() {
        return id;
    }

    public void setId(String value) {
        id = value;
    }

    public String getUrn() {
        return urn;
    }

    public void setUrn(String value) {
        urn = value;
    }

    // public ResourceLink getSelfLink() {
    // return selfLink;
    // }
    //
    // public void setSelfLink(ResourceLink value) {
    // selfLink = value;
    // }
    //
    // public ResourceLink getParentLink() {
    // return parentLink;
    // }
    //
    // public void setParentLink(ResourceLink value) {
    // parentLink = value;
    // }

    // public ChildLinks getChildLinks() {
    // return childLinks;
    // }
    //
    // public void setChildLinks(ChildLinks value) {
    // childLinks = value;
    // }
    //
    // public String getManagementAppLink() {
    // return managementAppLink;
    // }
    //
    // public void setManagementAppLink(String value) {
    // managementAppLink = value;
    // }

    public InternationalString getName() {
        return name;
    }

    public void setName(InternationalString value) {
        name = value;
    }

    public InternationalString getAcronym() {
        return acronym;
    }

    public void setAcronym(InternationalString value) {
        acronym = value;
    }

    public Resource getSubjectArea() {
        return subjectArea;
    }

    public void setSubjectArea(Resource value) {
        subjectArea = value;
    }

    public List<Resource> getSecondarySubjectAreas() {
        return secondarySubjectAreas;
    }

    public void setSecondarySubjectAreas(List<Resource> value) {
        secondarySubjectAreas = value;
    }

    public InternationalString getObjective() {
        return objective;
    }

    public void setObjective(InternationalString value) {
        objective = value;
    }

    public InternationalString getDescription() {
        return description;
    }

    public void setDescription(InternationalString value) {
        description = value;
    }

    public Item getStatisticalOperationType() {
        return statisticalOperationType;
    }

    public void setStatisticalOperationType(Item value) {
        statisticalOperationType = value;
    }

    public Item getOfficialityType() {
        return officialityType;
    }

    public void setOfficialityType(Item value) {
        officialityType = value;
    }

    public Boolean getIndicatorSystem() {
        return indicatorSystem;
    }

    public void setIndicatorSystem(Boolean value) {
        indicatorSystem = value;
    }

    public List<Resource> getProducers() {
        return producers;
    }

    public void setProducers(List<Resource> value) {
        producers = value;
    }

    public List<Resource> getRegionalResponsibles() {
        return regionalResponsibles;
    }

    public void setRegionalResponsibles(List<Resource> value) {
        regionalResponsibles = value;
    }

    public List<Resource> getRegionalContributors() {
        return regionalContributors;
    }

    public void setRegionalContributors(List<Resource> value) {
        regionalContributors = value;
    }

    // public Date getCreatedDate() {
    // return createdDate;
    // }
    //
    // public void setCreatedDate(Date value) {
    // createdDate = value;
    // }

    public Date getInternalInventoryDate() {
        return internalInventoryDate;
    }

    public void setInternalInventoryDate(Date value) {
        internalInventoryDate = value;
    }

    public Boolean getCurrentlyActive() {
        return currentlyActive;
    }

    public void setCurrentlyActive(Boolean value) {
        currentlyActive = value;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status value) {
        status = value;
    }

    // public ProcStatus getProcStatus() {
    // return procStatus;
    // }
    //
    // public void setProcStatus(ProcStatus value) {
    // procStatus = value;
    // }

    public List<Resource> getPublishers() {
        return publishers;
    }

    public void setPublishers(List<Resource> value) {
        publishers = value;
    }

    public InternationalString getRelPolUsAc() {
        return relPolUsAc;
    }

    public void setRelPolUsAc(InternationalString value) {
        relPolUsAc = value;
    }

    public Boolean getReleaseCalendar() {
        return releaseCalendar;
    }

    public void setReleaseCalendar(Boolean value) {
        releaseCalendar = value;
    }

    public String getReleaseCalendarAccess() {
        return releaseCalendarAccess;
    }

    public void setReleaseCalendarAccess(String value) {
        releaseCalendarAccess = value;
    }

    public List<Resource> getUpdateFrequencies() {
        return updateFrequencies;
    }

    public void setUpdateFrequencies(List<Resource> value) {
        updateFrequencies = value;
    }

    public Resource getCurrentInternalInstance() {
        return currentInternalInstance;
    }

    // FIXME
    public void setCurrentInternalInstance(Resource value) {
        currentInternalInstance = value;
    }

    public Resource getCurrentInstance() {
        return currentInstance;
    }

    public void setCurrentInstance(Resource value) {
        currentInstance = value;
    }

    public Date getInventoryDate() {
        return inventoryDate;
    }

    public void setInventoryDate(Date value) {
        inventoryDate = value;
    }

    public InternationalString getRevPolicy() {
        return revPolicy;
    }

    public void setRevPolicy(InternationalString value) {
        revPolicy = value;
    }

    public InternationalString getRevPractice() {
        return revPractice;
    }

    public void setRevPractice(InternationalString value) {
        revPractice = value;
    }

    public Resource getContact() {
        return contact;
    }

    public void setContact(Resource value) {
        contact = value;
    }

    public List<InternationalString> getLegalActs() {
        return legalActs;
    }

    public void setLegalActs(List<InternationalString> value) {
        legalActs = value;
    }

    public List<InternationalString> getDataSharings() {
        return dataSharings;
    }

    public void setDataSharings(List<InternationalString> value) {
        dataSharings = value;
    }

    public InternationalString getConfidentialityPolicy() {
        return confidentialityPolicy;
    }

    public void setConfidentialityPolicy(InternationalString value) {
        confidentialityPolicy = value;
    }

    public InternationalString getConfidentialityDataTreatment() {
        return confidentialityDataTreatment;
    }

    public void setConfidentialityDataTreatment(InternationalString value) {
        confidentialityDataTreatment = value;
    }

    // public InternationalString getComment() {
    // return comment;
    // }
    //
    // public void setComment(InternationalString value) {
    // comment = value;
    // }

    public InternationalString getNotes() {
        return notes;
    }

    public void setNotes(InternationalString value) {
        notes = value;
    }

    // public String getTechnicianInCharge() {
    // return technicianInCharge;
    // }
    //
    // public void setTechnicianInCharge(String value) {
    // technicianInCharge = value;
    // }
    //
    // public String getAssistantTechnician() {
    // return assistantTechnician;
    // }
    //
    // public void setAssistantTechnician(String value) {
    // assistantTechnician = value;
    // }

    public InternationalString getGenderPerspective() {
        return genderPerspective;
    }

    public void setGenderPerspective(InternationalString value) {
        genderPerspective = value;
    }

    // public String getKind() {
    // return kind;
    // }
    //
    // public void setKind(String value) {
    // kind = value;
    // }

}
