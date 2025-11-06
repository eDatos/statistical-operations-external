package es.gobcan.istac.statistical.operations.external.web.dto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.siemac.metamac.rest.common.v1_0.domain.InternationalString;
import org.siemac.metamac.rest.common.v1_0.domain.Item;
import org.siemac.metamac.rest.common.v1_0.domain.Resource;

public class Operation {

    protected String                    id;
    protected String                    urn;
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
    protected List<Resource>            responsibles;
    protected List<Resource>            contributors;
    protected Boolean                   currentlyActive;
    protected Status                    status;
    protected EdatosMigrationStatus     edatosMigrationStatus;
    protected List<Resource>            publishers;
    protected InternationalString       relPolUsAc;
    protected Boolean                   releaseCalendar;
    protected String                    releaseCalendarAccess;
    protected List<Resource>            updateFrequencies;
    protected Resource                  currentInstance;
    protected Date                      inventoryDate;
    protected Date                      internalInventoryDate;
    protected InternationalString       revPolicy;
    protected InternationalString       revPractice;
    protected List<InternationalString> statisticaOperationUrls;
    protected List<InternationalString> statisticaOperationUrlNames;
    protected Resource                  contact;
    protected List<InternationalString> legalActs;
    protected List<InternationalString> dataSharings;
    protected InternationalString       confidentialityPolicy;
    protected InternationalString       confidentialityDataTreatment;
    protected InternationalString       notes;
    protected InternationalString       genderPerspective;
    protected String                    statisticPlanCode;
    protected Boolean                   diffusionAndPublicationVisible;
    protected Boolean                   disaggregationBySex;
    protected Boolean                   disaggregationByAge;
    protected Boolean                   disaggregationByNationality;
    protected Boolean                   disaggregationByDisability;

    protected String urlApi;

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

    public List<Resource> getResponsibles() {
        return responsibles;
    }

    public void setResponsibles(List<Resource> value) {
        responsibles = value;
    }

    public List<Resource> getContributors() {
        return contributors;
    }

    public void setContributors(List<Resource> value) {
        contributors = value;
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

    public EdatosMigrationStatus getEdatosMigrationStatus() {
        return edatosMigrationStatus;
    }

    public void setEdatosMigrationStatus(EdatosMigrationStatus edatosMigrationStatus) {
        this.edatosMigrationStatus = edatosMigrationStatus;
    }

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

    public Date getInternalInventoryDate() {
        return internalInventoryDate;
    }

    public void setInternalInventoryDate(Date internalInventoryDate) {
        this.internalInventoryDate = internalInventoryDate;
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

    public List<InternationalString> getStatisticaOperationUrls() {
        return statisticaOperationUrls;
    }

    public void setStatisticaOperationUrls(List<InternationalString> value) {
        statisticaOperationUrls = value;
    }

    public List<InternationalString> getStatisticaOperationUrlNames() {
        return statisticaOperationUrlNames;
    }

    public void setStatisticaOperationUrlNames(List<InternationalString> value) {
        statisticaOperationUrlNames = value;
    }

    public List<StatisticalOperationUrl> getStatisticalOperationUrlsPairs() {
        List<StatisticalOperationUrl> statisticalOperationUrlsPairs = new ArrayList<>();
        if (statisticaOperationUrlNames != null && statisticaOperationUrls != null) {
            int size = Math.min(statisticaOperationUrlNames.size(), statisticaOperationUrls.size());
            for (int i = 0; i < size; i++) {
                statisticalOperationUrlsPairs.add(new StatisticalOperationUrl(
                    statisticaOperationUrlNames.get(i),
                    statisticaOperationUrls.get(i)
                ));
            }
        }
        return statisticalOperationUrlsPairs;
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

    public InternationalString getNotes() {
        return notes;
    }

    public void setNotes(InternationalString value) {
        notes = value;
    }

    public InternationalString getGenderPerspective() {
        return genderPerspective;
    }

    public void setGenderPerspective(InternationalString value) {
        genderPerspective = value;
    }

    public String getStatisticPlanCode() {
        return statisticPlanCode;
    }

    public void setStatisticPlanCode(String statisticPlanCode) {
        this.statisticPlanCode = statisticPlanCode;
    }

    public Boolean getDiffusionAndPublicationVisible() {
        return diffusionAndPublicationVisible;
    }

    public void setDiffusionAndPublicationVisible(Boolean diffusionAndPublicationVisible) {
        this.diffusionAndPublicationVisible = diffusionAndPublicationVisible;
    }

    public Boolean getDisaggregationBySex() {
        return disaggregationBySex;
    }

    public void setDisaggregationBySex(Boolean value) {
        this.disaggregationBySex = value;
    }

    public Boolean getDisaggregationByAge() {
        return disaggregationByAge;
    }

    public void setDisaggregationByAge(Boolean value) {
        this.disaggregationByAge = value;
    }

    public Boolean getDisaggregationByNationality() {
        return disaggregationByNationality;
    }

    public void setDisaggregationByNationality(Boolean value) {
        this.disaggregationByNationality = value;
    }

    public Boolean getDisaggregationByDisability() {
        return disaggregationByDisability;
    }

    public void setDisaggregationByDisability(Boolean value) {
        this.disaggregationByDisability = value;
    }

    public String getUrlApi() {
        return urlApi;
    }

    public void setUrlApi(String value) {
        urlApi = value;
    }
}
