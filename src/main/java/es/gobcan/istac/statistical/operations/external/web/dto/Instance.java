package es.gobcan.istac.statistical.operations.external.web.dto;

import java.util.Date;
import java.util.List;

import org.siemac.metamac.rest.common.v1_0.domain.InternationalString;
import org.siemac.metamac.rest.common.v1_0.domain.Item;
import org.siemac.metamac.rest.common.v1_0.domain.Resource;

public class Instance {

    protected String              id;
    protected String              urn;
    protected InternationalString name;
    protected InternationalString acronym;
    protected Resource            statisticalOperation;
    protected Resource            successor;
    protected Resource            predecessor;
    protected InternationalString dataDescription;
    protected InternationalString statisticalPopulation;
    protected List<Resource>      statisticalUnits;
    protected List<Resource>      geographicGranularity;
    protected InternationalString geographicComparability;
    protected List<Resource>      temporalGranularity;
    protected InternationalString temporalComparability;
    protected String              basePeriod;
    protected List<Resource>      unitMeasures;
    protected InternationalString statConcDefsDescription;
    protected List<Resource>      statConcDefs;
    protected InternationalString classSystemsDescription;
    protected List<Resource>      classSystems;
    protected InternationalString docMethod;
    protected Item                statisticalOperationSource;
    protected Item                collMethod;
    protected List<Resource>      publicInformationSuppliers;
    protected InternationalString privateInformationSuppliers;
    protected List<Resource>      freqColls;
    protected InternationalString dataValidation;
    protected InternationalString dataCompilation;
    protected InternationalString adjustment;
    protected InternationalString seasonalAdjustment;
    protected Date                inventoryDate;
    protected Date                internalInventoryDate;
    protected InternationalString qualityDoc;
    protected InternationalString qualityAssure;
    protected InternationalString qualityAssmnt;
    protected InternationalString userNeeds;
    protected InternationalString userSat;
    protected InternationalString completeness;
    protected InternationalString timeliness;
    protected InternationalString punctuality;
    protected InternationalString accuracyOverall;
    protected InternationalString samplingErr;
    protected InternationalString nonsamplingErr;
    protected InternationalString coverageErr;
    protected InternationalString measurementErr;
    protected InternationalString modelErr;
    protected InternationalString nonResponseErr;
    protected InternationalString processingErr;
    protected InternationalString coherXDom;
    protected InternationalString coherInternal;
    protected InternationalString coherNationalAccounts;
    protected InternationalString coherSubanualAnual;
    protected InternationalString comment;
    protected Boolean                   disaggregationBySex;
    protected Boolean                   disaggregationByAge;
    protected Boolean                   disaggregationByNationality;
    protected Boolean                   disaggregationByDisability;
    protected String              urlApi;
    protected Boolean                   disaggregationBySex;
    protected Boolean                   disaggregationByAge;
    protected Boolean                   disaggregationByNationality;
    protected Boolean                   disaggregationByDisability;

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

    public Resource getStatisticalOperation() {
        return statisticalOperation;
    }

    public void setStatisticalOperation(Resource value) {
        statisticalOperation = value;
    }

    public Resource getSuccessor() {
        return successor;
    }

    public void setSuccessor(Resource value) {
        successor = value;
    }

    public Resource getPredecessor() {
        return predecessor;
    }

    public void setPredecessor(Resource value) {
        predecessor = value;
    }

    public InternationalString getDataDescription() {
        return dataDescription;
    }

    public void setDataDescription(InternationalString value) {
        dataDescription = value;
    }

    public InternationalString getStatisticalPopulation() {
        return statisticalPopulation;
    }

    public void setStatisticalPopulation(InternationalString value) {
        statisticalPopulation = value;
    }

    public List<Resource> getStatisticalUnits() {
        return statisticalUnits;
    }

    public void setStatisticalUnits(List<Resource> value) {
        statisticalUnits = value;
    }

    public List<Resource> getGeographicGranularity() {
        return geographicGranularity;
    }

    public void setGeographicGranularity(List<Resource> value) {
        geographicGranularity = value;
    }

    public InternationalString getGeographicComparability() {
        return geographicComparability;
    }

    public void setGeographicComparability(InternationalString value) {
        geographicComparability = value;
    }

    public List<Resource> getTemporalGranularity() {
        return temporalGranularity;
    }

    public void setTemporalGranularity(List<Resource> value) {
        temporalGranularity = value;
    }

    public InternationalString getTemporalComparability() {
        return temporalComparability;
    }

    public void setTemporalComparability(InternationalString value) {
        temporalComparability = value;
    }

    public String getBasePeriod() {
        return basePeriod;
    }

    public void setBasePeriod(String value) {
        basePeriod = value;
    }

    public List<Resource> getUnitMeasures() {
        return unitMeasures;
    }

    public void setUnitMeasures(List<Resource> value) {
        unitMeasures = value;
    }

    public InternationalString getStatConcDefsDescription() {
        return statConcDefsDescription;
    }

    public void setStatConcDefsDescription(InternationalString value) {
        statConcDefsDescription = value;
    }

    public List<Resource> getStatConcDefs() {
        return statConcDefs;
    }

    public void setStatConcDefs(List<Resource> value) {
        statConcDefs = value;
    }

    public InternationalString getClassSystemsDescription() {
        return classSystemsDescription;
    }

    public void setClassSystemsDescription(InternationalString value) {
        classSystemsDescription = value;
    }

    public List<Resource> getClassSystems() {
        return classSystems;
    }

    public void setClassSystems(List<Resource> value) {
        classSystems = value;
    }

    public InternationalString getDocMethod() {
        return docMethod;
    }

    public void setDocMethod(InternationalString value) {
        docMethod = value;
    }

    public Item getStatisticalOperationSource() {
        return statisticalOperationSource;
    }

    public void setStatisticalOperationSource(Item value) {
        statisticalOperationSource = value;
    }

    public Item getCollMethod() {
        return collMethod;
    }

    public void setCollMethod(Item value) {
        collMethod = value;
    }

    public List<Resource> getPublicInformationSuppliers() {
        return publicInformationSuppliers;
    }

    public void setPublicInformationSuppliers(List<Resource> value) {
        publicInformationSuppliers = value;
    }

    public InternationalString getPrivateInformationSuppliers() {
        return privateInformationSuppliers;
    }

    public void setPrivateInformationSuppliers(InternationalString privateInformationSuppliers) {
        this.privateInformationSuppliers = privateInformationSuppliers;
    }

    public List<Resource> getFreqColls() {
        return freqColls;
    }

    public void setFreqColls(List<Resource> value) {
        freqColls = value;
    }

    public InternationalString getDataValidation() {
        return dataValidation;
    }

    public void setDataValidation(InternationalString value) {
        dataValidation = value;
    }

    public InternationalString getDataCompilation() {
        return dataCompilation;
    }

    public void setDataCompilation(InternationalString value) {
        dataCompilation = value;
    }

    public InternationalString getAdjustment() {
        return adjustment;
    }

    public void setAdjustment(InternationalString value) {
        adjustment = value;
    }

    public InternationalString getSeasonalAdjustment() {
        return seasonalAdjustment;
    }

    public void setSeasonalAdjustment(InternationalString value) {
        seasonalAdjustment = value;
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

    public InternationalString getQualityDoc() {
        return qualityDoc;
    }

    public void setQualityDoc(InternationalString value) {
        qualityDoc = value;
    }

    public InternationalString getQualityAssure() {
        return qualityAssure;
    }

    public void setQualityAssure(InternationalString value) {
        qualityAssure = value;
    }

    public InternationalString getQualityAssmnt() {
        return qualityAssmnt;
    }

    public void setQualityAssmnt(InternationalString value) {
        qualityAssmnt = value;
    }

    public InternationalString getUserNeeds() {
        return userNeeds;
    }

    public void setUserNeeds(InternationalString value) {
        userNeeds = value;
    }

    public InternationalString getUserSat() {
        return userSat;
    }

    public void setUserSat(InternationalString value) {
        userSat = value;
    }

    public InternationalString getCompleteness() {
        return completeness;
    }

    public void setCompleteness(InternationalString value) {
        completeness = value;
    }

    public InternationalString getTimeliness() {
        return timeliness;
    }

    public void setTimeliness(InternationalString value) {
        timeliness = value;
    }

    public InternationalString getPunctuality() {
        return punctuality;
    }

    public void setPunctuality(InternationalString value) {
        punctuality = value;
    }

    public InternationalString getAccuracyOverall() {
        return accuracyOverall;
    }

    public void setAccuracyOverall(InternationalString value) {
        accuracyOverall = value;
    }

    public InternationalString getSamplingErr() {
        return samplingErr;
    }

    public void setSamplingErr(InternationalString value) {
        samplingErr = value;
    }

    public InternationalString getNonsamplingErr() {
        return nonsamplingErr;
    }

    public void setNonsamplingErr(InternationalString value) {
        nonsamplingErr = value;
    }

    public InternationalString getCoverageErr() {
        return coverageErr;
    }

    public void setCoverageErr(InternationalString value) {
        coverageErr = value;
    }

    public InternationalString getMeasurementErr() {
        return measurementErr;
    }

    public void setMeasurementErr(InternationalString value) {
        measurementErr = value;
    }

    public InternationalString getModelErr() {
        return modelErr;
    }

    public void setModelErr(InternationalString value) {
        modelErr = value;
    }

    public InternationalString getNonResponseErr() {
        return nonResponseErr;
    }

    public void setNonResponseErr(InternationalString value) {
        nonResponseErr = value;
    }

    public InternationalString getProcessingErr() {
        return processingErr;
    }

    public void setProcessingErr(InternationalString value) {
        processingErr = value;
    }

    public InternationalString getCoherXDom() {
        return coherXDom;
    }

    public void setCoherXDom(InternationalString value) {
        coherXDom = value;
    }

    public InternationalString getCoherInternal() {
        return coherInternal;
    }

    public void setCoherInternal(InternationalString value) {
        coherInternal = value;
    }

    public InternationalString getCoherNationalAccounts() {
        return coherNationalAccounts;
    }

    public void setCoherNationalAccounts(InternationalString value) {
        coherNationalAccounts = value;
    }

    public InternationalString getCoherSubanualAnual() {
        return coherSubanualAnual;
    }

    public void setCoherSubanualAnual(InternationalString value) {
        coherSubanualAnual = value;
    }

    public InternationalString getComment() {
        return comment;
    }

    public void setComment(InternationalString value) {
        comment = value;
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

}
