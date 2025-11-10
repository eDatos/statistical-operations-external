package es.gobcan.istac.statistical.operations.external.mapper;

import es.gobcan.istac.statistical.operations.external.web.dto.EdatosMigrationStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.siemac.metamac.rest.common.v1_0.domain.InternationalString;
import org.siemac.metamac.rest.common.v1_0.domain.Resource;
import org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.ResourceInternal;

import es.gobcan.istac.statistical.operations.external.web.dto.Instance;
import es.gobcan.istac.statistical.operations.external.web.dto.Operation;
import es.gobcan.istac.statistical.operations.external.web.dto.StatisticalOperationUrl;
import es.gobcan.istac.statistical.operations.external.web.dto.Status;

public class OperationsInternalRestMapper {

    public static Operation operationToDto(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Operation operationRest) {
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
        operationDto.setDisaggregationBySex(operationRest.getDisaggregationBySex());
        operationDto.setDisaggregationByAge(operationRest.getDisaggregationByAge());
        operationDto.setDisaggregationByNationality(operationRest.getDisaggregationByNationality());
        operationDto.setDisaggregationByDisability(operationRest.getDisaggregationByDisability());
        operationDto.setStatus(statusToStatus(operationRest.getStatus()));
        operationDto.setEdatosMigrationStatus(edatosMigrationStatusToEdatosMigrationStatus(operationRest.getEdatosMigrationStatus()));
        operationDto.setPublishers(listBaseToResourcesDto(operationRest.getPublishers() != null ? operationRest.getPublishers().getPublishers() : null));
        operationDto.setRelPolUsAc(operationRest.getRelPolUsAc());
        operationDto.setReleaseCalendar(operationRest.getReleaseCalendar());
        operationDto.setReleaseCalendarAccess(operationRest.getReleaseCalendarAccess());
        operationDto.setUpdateFrequencies(listBaseToResourcesDto(operationRest.getUpdateFrequencies() != null ? operationRest.getUpdateFrequencies().getUpdateFrequencies() : null));
        operationDto.setCurrentInstance(operationRest.getCurrentInternalInstance()); // Internal in this case
        operationDto.setInventoryDate(operationRest.getInventoryDate());
        operationDto.setInternalInventoryDate(operationRest.getInternalInventoryDate());
        operationDto.setRevPolicy(operationRest.getRevPolicy());
        operationDto.setRevPractice(operationRest.getRevPractice());
        operationDto.setStatisticalOperationUrls(mapStatisticalOperationUrls(operationRest));
        operationDto.setContact(operationRest.getContact());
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

    public static Instance instanceToDto(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Instance instanceRest) {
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
        instanceDTO.setPublicInformationSuppliers(listBaseToResourcesDto(instanceRest.getPublicInformationSuppliers() != null ? instanceRest.getPublicInformationSuppliers().getPublicInformationSuppliers() : null));
        instanceDTO.setPrivateInformationSuppliers(instanceRest.getPrivateInformationSuppliers());
        instanceDTO.setFreqColls(listBaseToResourcesDto(instanceRest.getFreqColls() != null ? instanceRest.getFreqColls().getFreqColls() : null));
        instanceDTO.setDataValidation(instanceRest.getDataValidation());
        instanceDTO.setDataCompilation(instanceRest.getDataCompilation());
        instanceDTO.setAdjustment(instanceRest.getAdjustment());
        instanceDTO.setInventoryDate(instanceRest.getInventoryDate());
        instanceDTO.setInternalInventoryDate(instanceRest.getInternalInventoryDate());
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
        instanceDTO.setCoherXDom(instanceRest.getCoherXDom());
        instanceDTO.setCoherInternal(instanceRest.getCoherInternal());
        instanceDTO.setComment(instanceRest.getComment());
        return instanceDTO;
    }

    public static List<Resource> listBaseToResourcesDto(List<ResourceInternal> list) {
        if (list == null) {
            return null;
        }
        ArrayList<Resource> resourcesDtoList = new ArrayList<Resource>();
        for (ResourceInternal resourceInternal : list) {
            resourcesDtoList.add(resourceInternal);
        }
        return resourcesDtoList;
    }

    private static List<StatisticalOperationUrl> mapStatisticalOperationUrls(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Operation operationRest) {

        if (operationRest.getStatisticalOperationUrls() == null) {
            return Collections.emptyList();
        }

        List<InternationalString> names = operationRest.getStatisticalOperationUrls().getNames();
        List<InternationalString> urls = operationRest.getStatisticalOperationUrls().getUrls();

        List<StatisticalOperationUrl> statisticalOperationUrls = new ArrayList<>();
        int size = Math.max(
            names != null ? names.size() : 0,
            urls != null ? urls.size() : 0
        );

        for (int i = 0; i < size; i++) {
            InternationalString name = (names != null && i < names.size()) ? names.get(i) : null;
            InternationalString url  = (urls != null && i < urls.size()) ? urls.get(i) : null;
            statisticalOperationUrls.add(new StatisticalOperationUrl(name, url));
        }

        return statisticalOperationUrls;
    }

    private static final Map<org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Status, Status> internalStatusToStatusEnum;
    private static final Map<org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.EdatosMigrationStatus, EdatosMigrationStatus> internalEdatosMigrationStatusToEdatosMigrationStatusEnum;

    static {
        internalStatusToStatusEnum = new EnumMap<>(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Status.class);
        internalStatusToStatusEnum.put(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Status.PRE_PLANNING, Status.PRE_PLANNING);
        internalStatusToStatusEnum.put(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Status.PLANNING, Status.PLANNING);
        internalStatusToStatusEnum.put(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Status.DESIGN, Status.DESIGN);
        internalStatusToStatusEnum.put(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Status.PRODUCTION, Status.PRODUCTION);
        internalStatusToStatusEnum.put(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Status.OUT_OF_PRINT, Status.OUT_OF_PRINT);
    }

    static {
        internalEdatosMigrationStatusToEdatosMigrationStatusEnum = new EnumMap<>(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.EdatosMigrationStatus.class);
        internalEdatosMigrationStatusToEdatosMigrationStatusEnum.put(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.EdatosMigrationStatus.NOT_STARTED, EdatosMigrationStatus.NOT_STARTED);
        internalEdatosMigrationStatusToEdatosMigrationStatusEnum.put(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.EdatosMigrationStatus.IN_PROGRESS, EdatosMigrationStatus.IN_PROGRESS);
        internalEdatosMigrationStatusToEdatosMigrationStatusEnum.put(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.EdatosMigrationStatus.COMPLETE, EdatosMigrationStatus.COMPLETE);
    }

    public static Status statusToStatus(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.Status internalStatus) {
        return internalStatusToStatusEnum.get(internalStatus);
    }

    public static EdatosMigrationStatus edatosMigrationStatusToEdatosMigrationStatus(org.siemac.metamac.rest.statistical_operations_internal.v1_0.domain.EdatosMigrationStatus internalEdatosMigrationStatus) {
        return internalEdatosMigrationStatusToEdatosMigrationStatusEnum.get(internalEdatosMigrationStatus);
    }

}
