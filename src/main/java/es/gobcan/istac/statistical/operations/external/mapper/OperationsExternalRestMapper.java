package es.gobcan.istac.statistical.operations.external.mapper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.siemac.metamac.rest.common.v1_0.domain.Resource;
import org.siemac.metamac.rest.statistical_operations.v1_0.domain.StatisticalOperationUrlEntry;

import es.gobcan.istac.statistical.operations.external.web.dto.Contact;
import es.gobcan.istac.statistical.operations.external.web.dto.ContactDetails;
import es.gobcan.istac.statistical.operations.external.web.dto.EdatosMigrationStatus;
import es.gobcan.istac.statistical.operations.external.web.dto.Instance;
import es.gobcan.istac.statistical.operations.external.web.dto.Operation;
import es.gobcan.istac.statistical.operations.external.web.dto.StatisticalOperationUrl;
import es.gobcan.istac.statistical.operations.external.web.dto.Status;

public class OperationsExternalRestMapper {

    public static Operation operationToDto(org.siemac.metamac.rest.statistical_operations.v1_0.domain.Operation operationRest) {
        Operation operationDto = new Operation();
        operationDto.setId(operationRest.getId());
        operationDto.setUrn(operationRest.getUrn());
        operationDto.setName(operationRest.getName());
        operationDto.setAcronym(operationRest.getAcronym());
        operationDto.setSubjectArea(operationRest.getSubjectArea());
        operationDto.setSecondarySubjectAreas(listBaseToResourcesDto(operationRest.getSecondarySubjectAreas() != null ? operationRest.getSecondarySubjectAreas().getSecondarySubjectAreas() : null));
        operationDto.setObjective(operationRest.getObjective());
        operationDto.setDescription(operationRest.getDescription());
        operationDto.setStatisticalOperationType(operationRest.getStatisticalOperationType());
        operationDto.setOfficialityType(operationRest.getOfficialityType());
        operationDto.setIndicatorSystem(operationRest.getIndicatorSystem());
        operationDto.setProducers(listBaseToResourcesDto(operationRest.getProducers() != null ? operationRest.getProducers().getProducers() : null));
        operationDto.setResponsibles(listBaseToResourcesDto(operationRest.getResponsibles() != null ? operationRest.getResponsibles().getResponsibles() : null));
        operationDto.setContributors(listBaseToResourcesDto(operationRest.getContributors() != null ? operationRest.getContributors().getContributors() : null));
        operationDto.setCurrentlyActive(operationRest.getCurrentlyActive());
        operationDto.setStatus(statusToStatus(operationRest.getStatus()));
        operationDto.setPublishers(listBaseToResourcesDto(operationRest.getPublishers() != null ? operationRest.getPublishers().getPublishers() : null));
        operationDto.setRelPolUsAc(operationRest.getRelPolUsAc());
        operationDto.setReleaseCalendar(operationRest.getReleaseCalendar());
        operationDto.setReleaseCalendarAccess(operationRest.getReleaseCalendarAccess());
        operationDto.setUpdateFrequencies(listBaseToResourcesDto(operationRest.getUpdateFrequencies() != null ? operationRest.getUpdateFrequencies().getUpdateFrequencies() : null));
        operationDto.setCurrentInstance(operationRest.getCurrentInstance()); // External in this case
        operationDto.setInventoryDate(operationRest.getInventoryDate());
        operationDto.setInternalInventoryDate(null); // Unavailable on external API
        operationDto.setRevPolicy(operationRest.getRevPolicy());
        operationDto.setRevPractice(operationRest.getRevPractice());
        operationDto.setStatisticalOperationUrls(mapStatisticalOperationUrls(operationRest));
        operationDto.setContact(operationRest.getContact());
        operationDto.setContactDetails(mapContactDetails(operationRest));
        operationDto.setLegalActs(operationRest.getLegalActs() != null ? operationRest.getLegalActs().getLegalActs() : null);
        operationDto.setDataSharings(operationRest.getDataSharings() != null ? operationRest.getDataSharings().getDataSharings() : null);
        operationDto.setConfidentialityPolicy(operationRest.getConfidentialityPolicy());
        operationDto.setConfidentialityDataTreatment(operationRest.getConfidentialityDataTreatment());
        operationDto.setNotes(operationRest.getNotes());
        operationDto.setGenderPerspective(operationRest.getGenderPerspective());
        operationDto.setStatisticPlanCode(operationRest.getStatisticPlanCode());
        operationDto.setDiffusionAndPublicationVisible(operationRest.getDiffusionAndPublicationVisible());
        operationDto.setUrlApi(operationRest.getSelfLink().getHref());
        return operationDto;
    }

    public static Instance instanceToDto(org.siemac.metamac.rest.statistical_operations.v1_0.domain.Instance instanceRest) {
        Instance instanceDTO = new Instance();
        instanceDTO.setId(instanceRest.getId());
        instanceDTO.setUrn(instanceRest.getUrn());
        instanceDTO.setName(instanceRest.getName());
        instanceDTO.setAcronym(instanceRest.getAcronym());
        instanceDTO.setStatisticalOperation(instanceRest.getStatisticalOperation());
        instanceDTO.setSuccessor(instanceRest.getSuccessor());
        instanceDTO.setPredecessor(instanceRest.getPredecessor());
        instanceDTO.setDataDescription(instanceRest.getDataDescription());
        instanceDTO.setStatisticalPopulation(instanceRest.getStatisticalPopulation());
        instanceDTO.setStatisticalUnits(listBaseToResourcesDto(instanceRest.getStatisticalUnits() != null ? instanceRest.getStatisticalUnits().getStatisticalUnits() : null));
        instanceDTO.setGeographicGranularity(listBaseToResourcesDto(instanceRest.getGeographicGranularity() != null ? instanceRest.getGeographicGranularity().getGeographicGranularities() : null));
        instanceDTO.setGeographicComparability(instanceRest.getGeographicComparability());
        instanceDTO.setTemporalGranularity(listBaseToResourcesDto(instanceRest.getTemporalGranularity() != null ? instanceRest.getTemporalGranularity().getTemporalGranularities() : null));
        instanceDTO.setTemporalComparability(instanceRest.getTemporalComparability());
        instanceDTO.setBasePeriod(instanceRest.getBasePeriod());
        instanceDTO.setUnitMeasures(listBaseToResourcesDto(instanceRest.getUnitMeasures() != null ? instanceRest.getUnitMeasures().getUnitMeasures() : null));
        instanceDTO.setStatConcDefsDescription(instanceRest.getStatConcDefsDescription());
        instanceDTO.setStatConcDefs(listBaseToResourcesDto(instanceRest.getStatConcDefs() != null ? instanceRest.getStatConcDefs().getStatConcDefs() : null));
        instanceDTO.setClassSystemsDescription(instanceRest.getClassSystemsDescription());
        instanceDTO.setClassSystems(listBaseToResourcesDto(instanceRest.getClassSystems() != null ? instanceRest.getClassSystems().getClassSystems() : null));
        instanceDTO.setDocMethod(instanceRest.getDocMethod());
        instanceDTO.setStatisticalOperationSource(instanceRest.getStatisticalOperationSource());
        instanceDTO.setCollMethod(instanceRest.getCollMethod());
        instanceDTO.setPublicInformationSuppliers(
                listBaseToResourcesDto(instanceRest.getPublicInformationSuppliers() != null ? instanceRest.getPublicInformationSuppliers().getPublicInformationSuppliers() : null));
        instanceDTO.setPrivateInformationSuppliers(instanceRest.getPrivateInformationSuppliers());
        instanceDTO.setFreqColls(listBaseToResourcesDto(instanceRest.getFreqColls() != null ? instanceRest.getFreqColls().getFreqColls() : null));
        instanceDTO.setDataValidation(instanceRest.getDataValidation());
        instanceDTO.setDataCompilation(instanceRest.getDataCompilation());
        instanceDTO.setAdjustment(instanceRest.getAdjustment());
        instanceDTO.setSeasonalAdjustment(instanceRest.getSeasonalAdjustment());
        instanceDTO.setInventoryDate(instanceRest.getInventoryDate());
        instanceDTO.setInternalInventoryDate(null); // Unavailable on external API
        instanceDTO.setQualityDoc(instanceRest.getQualityDoc());
        instanceDTO.setQualityAssure(instanceRest.getQualityAssure());
        instanceDTO.setQualityAssmnt(instanceRest.getQualityAssmnt());
        instanceDTO.setUserNeeds(instanceRest.getUserNeeds());
        instanceDTO.setUserSat(instanceRest.getUserSat());
        instanceDTO.setCompleteness(instanceRest.getCompleteness());
        instanceDTO.setTimeliness(instanceRest.getTimeliness());
        instanceDTO.setPunctuality(instanceRest.getPunctuality());
        instanceDTO.setAccuracyOverall(instanceRest.getAccuracyOverall());
        instanceDTO.setSamplingErr(instanceRest.getSamplingErr());
        instanceDTO.setNonsamplingErr(instanceRest.getNonsamplingErr());
        instanceDTO.setCoverageErr(instanceRest.getCoverageErr());
        instanceDTO.setMeasurementErr(instanceRest.getMeasurementErr());
        instanceDTO.setModelErr(instanceRest.getModelErr());
        instanceDTO.setNonResponseErr(instanceRest.getNonResponseErr());
        instanceDTO.setProcessingErr(instanceRest.getProcessingErr());
        instanceDTO.setCoherXDom(instanceRest.getCoherXDom());
        instanceDTO.setCoherInternal(instanceRest.getCoherInternal());
        instanceDTO.setCoherNationalAccounts(instanceRest.getCoherNationalAccounts());
        instanceDTO.setCoherSubanualAnual(instanceRest.getCoherSubanualAnual());
        instanceDTO.setComment(instanceRest.getComment());
        instanceDTO.setDisaggregationBySex(instanceRest.getDisaggregationBySex());
        instanceDTO.setDisaggregationByAge(instanceRest.getDisaggregationByAge());
        instanceDTO.setDisaggregationByNationality(instanceRest.getDisaggregationByNationality());
        instanceDTO.setDisaggregationByDisability(instanceRest.getDisaggregationByDisability());
        instanceDTO.setUrlApi(instanceRest.getSelfLink().getHref());
        instanceDTO.setDisaggregationBySex(instanceRest.getDisaggregationBySex());
        instanceDTO.setDisaggregationByAge(instanceRest.getDisaggregationByAge());
        instanceDTO.setDisaggregationByNationality(instanceRest.getDisaggregationByNationality());
        instanceDTO.setDisaggregationByDisability(instanceRest.getDisaggregationByDisability());
        return instanceDTO;
    }

    public static List<Resource> listBaseToResourcesDto(List<Resource> list) {
        return list;
    }

    private static List<StatisticalOperationUrl> mapStatisticalOperationUrls(org.siemac.metamac.rest.statistical_operations.v1_0.domain.Operation operationRest) {

        if (operationRest.getStatisticalOperationUrls() == null) {
            return Collections.emptyList();
        }

        List<StatisticalOperationUrlEntry> operationUrlEntryList = operationRest.getStatisticalOperationUrls().getOperationUrls();

        List<StatisticalOperationUrl> statisticalOperationUrls = new ArrayList<StatisticalOperationUrl>();

        for (int i = 0; i < operationUrlEntryList.size(); i++) {
            StatisticalOperationUrlEntry operationUrlEntry = operationUrlEntryList.get(i);
            StatisticalOperationUrl target = new StatisticalOperationUrl(operationUrlEntry.getName(), operationUrlEntry.getUrl());
            statisticalOperationUrls.add(target);
        }

        return statisticalOperationUrls;
    }

    private static ContactDetails mapContactDetails(org.siemac.metamac.rest.statistical_operations.v1_0.domain.Operation operationRest) {

        if (operationRest.getContactDetails() == null) {
            return null;
        }

        org.siemac.metamac.rest.statistical_operations.v1_0.domain.Contacts restContacts = operationRest.getContactDetails();

        ContactDetails contactDetails = new ContactDetails();
        contactDetails.setTotal(restContacts.getTotal());

        if (restContacts.getContacts() != null) {
            for (org.siemac.metamac.rest.statistical_operations.v1_0.domain.Contact restContact : restContacts.getContacts()) {

                Contact contact = new Contact();

                contact.setId(restContact.getId());
                contact.setName(restContact.getName());
                contact.setOrganisationUnit(restContact.getOrganisationUnit());
                contact.setResponsibility(restContact.getResponsibility());

                if (restContact.getTelephones() != null) {
                    contact.setTelephones(new ArrayList<>(restContact.getTelephones()));
                }
                if (restContact.getFaxes() != null) {
                    contact.setFaxes(new ArrayList<>(restContact.getFaxes()));
                }
                if (restContact.getUrls() != null) {
                    contact.setUrls(restContact.getUrls().stream().map(Object::toString).collect(Collectors.toList()));
                }
                if (restContact.getEmails() != null) {
                    contact.setEmails(new ArrayList<>(restContact.getEmails()));
                }
                contactDetails.addContact(contact);
            }
        }
        return contactDetails;
    }

    private static final Map<org.siemac.metamac.rest.statistical_operations.v1_0.domain.Status, Status>                               externalStatusToStatusEnum;
    private static final Map<org.siemac.metamac.rest.statistical_operations.v1_0.domain.EdatosMigrationStatus, EdatosMigrationStatus> externalEdatosMigrationStatusToEdatosMigrationStatusEnum;

    static {
        externalStatusToStatusEnum = new EnumMap<>(org.siemac.metamac.rest.statistical_operations.v1_0.domain.Status.class);
        externalStatusToStatusEnum.put(org.siemac.metamac.rest.statistical_operations.v1_0.domain.Status.PRE_PLANNING, Status.PRE_PLANNING);
        externalStatusToStatusEnum.put(org.siemac.metamac.rest.statistical_operations.v1_0.domain.Status.PLANNING, Status.PLANNING);
        externalStatusToStatusEnum.put(org.siemac.metamac.rest.statistical_operations.v1_0.domain.Status.DESIGN, Status.DESIGN);
        externalStatusToStatusEnum.put(org.siemac.metamac.rest.statistical_operations.v1_0.domain.Status.PRODUCTION, Status.PRODUCTION);
        externalStatusToStatusEnum.put(org.siemac.metamac.rest.statistical_operations.v1_0.domain.Status.OUT_OF_PRINT, Status.OUT_OF_PRINT);
    }

    static {
        externalEdatosMigrationStatusToEdatosMigrationStatusEnum = new EnumMap<>(org.siemac.metamac.rest.statistical_operations.v1_0.domain.EdatosMigrationStatus.class);
        externalEdatosMigrationStatusToEdatosMigrationStatusEnum.put(org.siemac.metamac.rest.statistical_operations.v1_0.domain.EdatosMigrationStatus.NOT_STARTED, EdatosMigrationStatus.NOT_STARTED);
        externalEdatosMigrationStatusToEdatosMigrationStatusEnum.put(org.siemac.metamac.rest.statistical_operations.v1_0.domain.EdatosMigrationStatus.IN_PROGRESS, EdatosMigrationStatus.IN_PROGRESS);
        externalEdatosMigrationStatusToEdatosMigrationStatusEnum.put(org.siemac.metamac.rest.statistical_operations.v1_0.domain.EdatosMigrationStatus.COMPLETE, EdatosMigrationStatus.COMPLETE);
    }

    public static Status statusToStatus(org.siemac.metamac.rest.statistical_operations.v1_0.domain.Status internalStatus) {
        return externalStatusToStatusEnum.get(internalStatus);
    }

    public static EdatosMigrationStatus edatosMigrationStatusToEdatosMigrationStatus(org.siemac.metamac.rest.statistical_operations.v1_0.domain.EdatosMigrationStatus externalEdatosMigrationStatus) {
        return externalEdatosMigrationStatusToEdatosMigrationStatusEnum.get(externalEdatosMigrationStatus);
    }

}
