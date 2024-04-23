package es.gobcan.istac.statistical.operations.external.web.dto;

import java.util.Date;

import org.siemac.metamac.rest.common.v1_0.domain.ChildLinks;
import org.siemac.metamac.rest.common.v1_0.domain.InternationalString;
import org.siemac.metamac.rest.common.v1_0.domain.Item;
import org.siemac.metamac.rest.common.v1_0.domain.ResourceLink;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.DataSharings;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.LegalActs;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.ProcStatus;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Producers;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Publishers;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.RegionalContributors;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.RegionalResponsibles;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.ResourceInternal;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.SecondarySubjectAreas;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Status;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.UpdateFrequencies;

public class Operation {

    protected String                id;
    protected String                urn;
    protected ResourceLink          selfLink;
    protected ResourceLink          parentLink;
    protected ChildLinks            childLinks;
    protected String                managementAppLink;
    protected InternationalString   name;
    protected InternationalString   acronym;
    protected ResourceInternal      subjectArea;
    protected SecondarySubjectAreas secondarySubjectAreas;
    protected InternationalString   objective;
    protected InternationalString   description;
    protected Item                  statisticalOperationType;
    protected Item                  officialityType;
    protected Boolean               indicatorSystem;
    protected Producers             producers;
    protected RegionalResponsibles  regionalResponsibles;
    protected RegionalContributors  regionalContributors;
    protected Date                  createdDate;
    protected Date                  internalInventoryDate;
    protected Boolean               currentlyActive;
    protected Status                status;
    protected ProcStatus            procStatus;
    protected Publishers            publishers;
    protected InternationalString   relPolUsAc;
    protected Boolean               releaseCalendar;
    protected String                releaseCalendarAccess;
    protected UpdateFrequencies     updateFrequencies;
    protected ResourceInternal      currentInternalInstance;
    protected ResourceInternal      currentInstance;
    protected Date                  inventoryDate;
    protected InternationalString   revPolicy;
    protected InternationalString   revPractice;
    protected ResourceInternal      contact;
    protected LegalActs             legalActs;
    protected DataSharings          dataSharings;
    protected InternationalString   confidentialityPolicy;
    protected InternationalString   confidentialityDataTreatment;
    protected InternationalString   comment;
    protected InternationalString   notes;
    protected String                technicianInCharge;
    protected String                assistantTechnician;
    protected InternationalString   genderPerspective;
    protected String                kind;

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

    public ResourceLink getSelfLink() {
        return selfLink;
    }

    public void setSelfLink(ResourceLink value) {
        selfLink = value;
    }

    public ResourceLink getParentLink() {
        return parentLink;
    }

    public void setParentLink(ResourceLink value) {
        parentLink = value;
    }

    public ChildLinks getChildLinks() {
        return childLinks;
    }

    public void setChildLinks(ChildLinks value) {
        childLinks = value;
    }

    public String getManagementAppLink() {
        return managementAppLink;
    }

    public void setManagementAppLink(String value) {
        managementAppLink = value;
    }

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

    public ResourceInternal getSubjectArea() {
        return subjectArea;
    }

    public void setSubjectArea(ResourceInternal value) {
        subjectArea = value;
    }

    public SecondarySubjectAreas getSecondarySubjectAreas() {
        return secondarySubjectAreas;
    }

    public void setSecondarySubjectAreas(SecondarySubjectAreas value) {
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

    public Producers getProducers() {
        return producers;
    }

    public void setProducers(Producers value) {
        producers = value;
    }

    public RegionalResponsibles getRegionalResponsibles() {
        return regionalResponsibles;
    }

    public void setRegionalResponsibles(RegionalResponsibles value) {
        regionalResponsibles = value;
    }

    public RegionalContributors getRegionalContributors() {
        return regionalContributors;
    }

    public void setRegionalContributors(RegionalContributors value) {
        regionalContributors = value;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date value) {
        createdDate = value;
    }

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

    public ProcStatus getProcStatus() {
        return procStatus;
    }

    public void setProcStatus(ProcStatus value) {
        procStatus = value;
    }

    public Publishers getPublishers() {
        return publishers;
    }

    public void setPublishers(Publishers value) {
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

    public UpdateFrequencies getUpdateFrequencies() {
        return updateFrequencies;
    }

    public void setUpdateFrequencies(UpdateFrequencies value) {
        updateFrequencies = value;
    }

    public ResourceInternal getCurrentInternalInstance() {
        return currentInternalInstance;
    }

    public void setCurrentInternalInstance(ResourceInternal value) {
        currentInternalInstance = value;
    }

    public ResourceInternal getCurrentInstance() {
        return currentInstance;
    }

    public void setCurrentInstance(ResourceInternal value) {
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

    public ResourceInternal getContact() {
        return contact;
    }

    public void setContact(ResourceInternal value) {
        contact = value;
    }

    public LegalActs getLegalActs() {
        return legalActs;
    }

    public void setLegalActs(LegalActs value) {
        legalActs = value;
    }

    public DataSharings getDataSharings() {
        return dataSharings;
    }

    public void setDataSharings(DataSharings value) {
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

    public InternationalString getComment() {
        return comment;
    }

    public void setComment(InternationalString value) {
        comment = value;
    }

    public InternationalString getNotes() {
        return notes;
    }

    public void setNotes(InternationalString value) {
        notes = value;
    }

    public String getTechnicianInCharge() {
        return technicianInCharge;
    }

    public void setTechnicianInCharge(String value) {
        technicianInCharge = value;
    }

    public String getAssistantTechnician() {
        return assistantTechnician;
    }

    public void setAssistantTechnician(String value) {
        assistantTechnician = value;
    }

    public InternationalString getGenderPerspective() {
        return genderPerspective;
    }

    public void setGenderPerspective(InternationalString value) {
        genderPerspective = value;
    }

    public String getKind() {
        return kind;
    }

    public void setKind(String value) {
        kind = value;
    }

}
