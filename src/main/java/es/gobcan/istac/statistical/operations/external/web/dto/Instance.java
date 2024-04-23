package es.gobcan.istac.statistical.operations.external.web.dto;

import java.util.Date;
import java.util.List;

import org.siemac.metamac.rest.common.v1_0.domain.InternationalString;
import org.siemac.metamac.rest.common.v1_0.domain.Item;
import org.siemac.metamac.rest.common.v1_0.domain.Resource;

public class Instance {

    protected String              id;
    protected String              urn;
    // protected ResourceLink selfLink;
    // protected ResourceLink parentLink;
    // protected ChildLinks childLinks;
    // protected String managementAppLink;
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
    protected List<Resource>      measures;
    protected InternationalString statConcDefsDescription;
    protected List<Resource>      statConcDefs;
    protected InternationalString classSystemsDescription;
    protected List<Resource>      classSystems;
    // protected Item instanceType;
    // protected Date createdDate;
    protected Date                internalInventoryDate;
    // protected ProcStatus procStatus;
    protected InternationalString docMethod;
    protected Item                statisticalOperationSource;
    protected Item                collMethod;
    protected List<Resource>      informationSuppliers;
    protected List<Resource>      freqColls;
    protected InternationalString dataValidation;
    protected InternationalString dataCompilation;
    protected InternationalString adjustment;
    // protected InternationalString costBurden;
    // protected List<Item> costs;
    protected Date                inventoryDate;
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
    protected InternationalString coherXDom;
    protected InternationalString coherInternal;
    protected InternationalString comment;
    // protected InternationalString notes;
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
    //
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

    public List<Resource> getMeasures() {
        return measures;
    }

    public void setMeasures(List<Resource> value) {
        measures = value;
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

    // public Item getInstanceType() {
    // return instanceType;
    // }
    //
    // public void setInstanceType(Item value) {
    // instanceType = value;
    // }
    //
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

    // public ProcStatus getProcStatus() {
    // return procStatus;
    // }
    //
    // public void setProcStatus(ProcStatus value) {
    // procStatus = value;
    // }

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

    public List<Resource> getInformationSuppliers() {
        return informationSuppliers;
    }

    public void setInformationSuppliers(List<Resource> value) {
        informationSuppliers = value;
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

    // public InternationalString getCostBurden() {
    // return costBurden;
    // }
    //
    // public void setCostBurden(InternationalString value) {
    // costBurden = value;
    // }
    //
    // public List<Item> getCosts() {
    // return costs;
    // }
    //
    // public void setCosts(List<Item> value) {
    // costs = value;
    // }

    public Date getInventoryDate() {
        return inventoryDate;
    }

    public void setInventoryDate(Date value) {
        inventoryDate = value;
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

    public InternationalString getComment() {
        return comment;
    }

    public void setComment(InternationalString value) {
        comment = value;
    }

    // public InternationalString getNotes() {
    // return notes;
    // }
    //
    // public void setNotes(InternationalString value) {
    // notes = value;
    // }
    //
    // public String getKind() {
    // return kind;
    // }
    //
    // public void setKind(String value) {
    // kind = value;
    // }

}
