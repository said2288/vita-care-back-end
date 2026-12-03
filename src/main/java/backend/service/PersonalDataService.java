package backend.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

import backend.dtos.Request.PatientRequestDto;
import backend.dtos.Response.*;
import backend.Enum.EnumPersonalData;

import backend.entity.*;

import backend.repository.*;

/**
 *
 * @author mohamad
 */

@Service
@Transactional
public class PersonalDataService {
    
   private final PersonalDataRepository personalDataRepository;
   private final PregnancyBirthRepository pregnancyBirthRepository;
   private final MedicalHistoryRepository medicalHistoryRepository;
   private final DevelopmentDataRepository developmentDataRepository;
   private final FoodRepository foodRepository;
   private final UnfurlRepository unfurlRepository;
   private final PlayRepository playRepository;
   private final DailyLivingActivitiesRepository dailyLivingActivitiesRepository;
   private final SensoryModulationRepository sensoryModulationRepository;

    PersonalDataService(PersonalDataRepository personalDataRepository,
                        PregnancyBirthRepository pregnancyBirthRepository,
                        MedicalHistoryRepository medicalHistoryRepository,
                        DevelopmentDataRepository developmentDataRepository,
                        FoodRepository foodRepository,
                        UnfurlRepository unfurlRepository,
                        PlayRepository playRepository,
                        DailyLivingActivitiesRepository dailyLivingActivitiesRepository, SensoryModulationRepository sensoryModulationRepository
    ) {
       this.personalDataRepository = personalDataRepository;
       this.pregnancyBirthRepository = pregnancyBirthRepository;
       this.medicalHistoryRepository = medicalHistoryRepository;
       this.developmentDataRepository = developmentDataRepository;
       this.foodRepository = foodRepository;
       this.unfurlRepository = unfurlRepository;
       this.playRepository = playRepository;
       this.dailyLivingActivitiesRepository = dailyLivingActivitiesRepository;
       this.sensoryModulationRepository = sensoryModulationRepository;
    }

    public EnumPersonalData creationFromPatient(PatientRequestDto dto) {

        if (personalDataRepository.existsByName(dto.getPersonalData().getChildsName())) {
            return EnumPersonalData.PATIENT_NOT_CREATED;
        }

        PersonalDataEntity personal = new PersonalDataEntity();
        fillPersonalData(personal, dto);

        personalDataRepository.save(personal);
        saveAllRelations(personal, dto);

        return EnumPersonalData.CREATED_PATIENT;
    }

    public List<PatientResponseDto> listAllPatientActive() {

        return personalDataRepository.findAllByActiveTrueOrderByChildsNameAsc()
                .stream()
                .map(this::convertPatientResponse)
                .collect(Collectors.toList());
    }

    public List<PatientResponseDto> listAllPatientDisabled() {

        return personalDataRepository.findAllByActiveFalseOrderByChildsNameAsc()
                .stream()
                .map(this::convertPatientResponse)
                .collect(Collectors.toList());
    }

    public EnumPersonalData disablePatient(long id) {
        return personalDataRepository.findById(id)
                .map(patient -> {
                    patient.setActive(false);
                    personalDataRepository.save(patient);
                    return EnumPersonalData.DISABLED_PATIENT;
                })
                .orElse(EnumPersonalData.ERROR_DISABLE_PATIENT);
    }

    public EnumPersonalData enablePatient(long id) {
        return personalDataRepository.findById(id)
                .map(patient -> {
                    patient.setActive(true);
                    personalDataRepository.save(patient);
                    return EnumPersonalData.ENABLE_PATIENT;
                })
                .orElse(EnumPersonalData.ERROR_ENABLE_PATIENT);
    }

    private void fillPersonalData(PersonalDataEntity personal, PatientRequestDto dto) {
        personal.setChildsName(dto.getPersonalData().getChildsName());
        personal.setDateBirth(dto.getPersonalData().getDateBirth());
        personal.setParentsName(dto.getPersonalData().getParentsName());
        personal.setWithWhomLive(dto.getPersonalData().getWithWhomLive());
        personal.setSchool(dto.getPersonalData().getSchool());
        personal.setFamilyComplaints(dto.getPersonalData().getFamilyComplaints());
        personal.setActive(true);
    }

    private void saveAllRelations(PersonalDataEntity personal, PatientRequestDto dto) {
        savePregnancyBirth(personal, dto);
        saveMedicalHistory(personal, dto);
        saveDevelopmentData(personal, dto);
        saveFood(personal, dto);
        saveUnfurl(personal, dto);
        savePlay(personal, dto);
        saveDailyLiving(personal, dto);
        saveSensoryModulation(personal, dto);
    }

    private void savePregnancyBirth(PersonalDataEntity personal, PatientRequestDto dto) {
        PregnancyBirthEntity entity = new PregnancyBirthEntity();
        entity.setHowWasThePregnancy(dto.getPregnancyBirth().getHowWasThePregnancy());
        entity.setHowWasTheBirth(dto.getPregnancyBirth().getHowWasTheBirth());
        entity.setApgar(dto.getPregnancyBirth().getApgar());
        entity.setBreastfeedingDifficulties(dto.getPregnancyBirth().getBreastfeedingDifficulties());

        entity.setPersonalDataPregnancyBirth(personal);
        pregnancyBirthRepository.save(entity);
    }

    private void saveMedicalHistory(PersonalDataEntity personal, PatientRequestDto dto) {
        MedicalHistoryEntity entity = new MedicalHistoryEntity();
        entity.setAllergy(dto.getMedicalHistory().getAllergy());
        entity.setMedication(dto.getMedicalHistory().getMedication());
        entity.setSurgeryOrHospitalized(dto.getMedicalHistory().getSurgeryOrHospitalized());
        entity.setProfessionalsWhoAccompany(dto.getMedicalHistory().getProfessionalsWhoAccompany());
        entity.setAnyDiagnosis(dto.getMedicalHistory().getAnyDiagnosis());
        entity.setRegularMedicalFollowUp(dto.getMedicalHistory().getRegularMedicalFollowUp());

        entity.setPersonalDataMedicalHistory(personal);
        medicalHistoryRepository.save(entity);
    }

    private void saveDevelopmentData(PersonalDataEntity personal, PatientRequestDto dto) {
        DevelopmentDataEntity entity = new DevelopmentDataEntity();
        entity.setWhatIsSleepLike(dto.getDevelopmentData().getWhatIsSleepLike());
        entity.setHeWasFussyBabyHeCriedLot(dto.getDevelopmentData().getHeWasFussyBabyHeCriedLot());
        entity.setCervicalControl(dto.getDevelopmentData().getCervicalControl());
        entity.setProneStay(dto.getDevelopmentData().getProneStay());
        entity.setRoll(dto.getDevelopmentData().getRoll());
        entity.setSit(dto.getDevelopmentData().getSit());
        entity.setCrawl(dto.getDevelopmentData().getCrawl());
        entity.setWalkingWithoutSupport(dto.getDevelopmentData().getWalkingWithoutSupport());
        entity.setExploreObjectsWithYourMouth(dto.getDevelopmentData().getExploreObjectsWithYourMouth());
        entity.setCanCommunicateEffectively(dto.getDevelopmentData().getCanCommunicateEffectively());

        entity.setPersonalDataDevelopmentData(personal);
        developmentDataRepository.save(entity);
    }

    private void saveFood(PersonalDataEntity personal, PatientRequestDto dto) {
        FoodEntity entity = new FoodEntity();
        entity.setHowWasFoodIntroduction(dto.getFood().getHowWasFoodIntroduction());
        entity.setChokingOnFoodOrLiquids(dto.getFood().getChokingOnFoodOrLiquids());
        entity.setFeaturesSelectivity(dto.getFood().getFeaturesSelectivity());
        entity.setChildCanRemainSeatedEat(dto.getFood().getChildCanRemainSeatedEat());

        entity.setPersonalDataFood(personal);
        foodRepository.save(entity);
    }

    private void saveUnfurl(PersonalDataEntity personal, PatientRequestDto dto) {
        UnfurlEntity entity = new UnfurlEntity();
        entity.setUseDiapers(dto.getUnfurl().getUseDiapers());
        entity.setPottyTrainingCompleted(dto.getUnfurl().getPottyTrainingCompleted());

        entity.setPersonalDataUnfurl(personal);
        unfurlRepository.save(entity);
    }

    private void savePlay(PersonalDataEntity personal, PatientRequestDto dto) {
        PlayEntity entity = new PlayEntity();
        entity.setFavoriteToys(dto.getPlay().getFavoriteToys());
        entity.setHasHyperfocus(dto.getPlay().getHasHyperfocus());

        entity.setPersonalDataPlay(personal);
        playRepository.save(entity);
    }

    private void saveDailyLiving(PersonalDataEntity personal, PatientRequestDto dto) {
        DailyLivingActivitiesEntity entity = new DailyLivingActivitiesEntity();
        entity.setFeeding(dto.getDailyLivingActivities().getFeeding());
        entity.setDressingUndressing(dto.getDailyLivingActivities().getDressingUndressing());
        entity.setBrushYourTeeth(dto.getDailyLivingActivities().getBrushYourTeeth());
        entity.setHaveBath(dto.getDailyLivingActivities().getHaveBath());
        entity.setPersonalCleanliness(dto.getDailyLivingActivities().getPersonalCleanliness());
        entity.setBathroomUse(dto.getDailyLivingActivities().getBathroomUse());

        entity.setPersonalDataDailyLivingActivities(personal);
        dailyLivingActivitiesRepository.save(entity);
    }

    private void saveSensoryModulation(PersonalDataEntity personal, PatientRequestDto dto) {
        SensoryModulationEntity entity = new SensoryModulationEntity();
        entity.setSuspendedEquipmentAcceptance(dto.getSensoryModulation().getSuspendedEquipmentAcceptance());
        entity.setVestibularStimulationBehavior(dto.getSensoryModulation().getVestibularStimulationBehavior());
        entity.setBehaviorAfterVestibularStimulation(dto.getSensoryModulation().getBehaviorAfterVestibularStimulation());

        entity.setPersonalDataSensoryModulation(personal);
        sensoryModulationRepository.save(entity);
    }

    private PatientResponseDto convertPatientResponse(PersonalDataEntity personal) {

        PatientResponseDto response = new PatientResponseDto();

        response.setPersonalData(mapperPersonalData(personal));
        response.setMedicalHistory(mapperMedicalHistory(personal));
        response.setPregnancyBirth(mapperPregnancyBirth(personal));
        response.setDevelopmentData(mapperDevelopmentData(personal));
        response.setFood(mapperFood(personal));
        response.setUnfurl(mapperUnfurl(personal));
        response.setPlay(mapperPlay(personal));
        response.setDailyLivingActivities(mapperDailyLiving(personal));
        response.setSensoryModulation(mapperSensoryModulation(personal));

        return response;
    }

    private PersonalDataResponseDto mapperPersonalData(PersonalDataEntity personal) {
        PersonalDataResponseDto dto = new PersonalDataResponseDto();

        dto.setId(personal.getId());
        dto.setChildsName(personal.getChildsName());
        dto.setDateBirth(personal.getDateBirth());
        dto.setParentsName(personal.getParentsName());
        dto.setWithWhomLive(personal.getWithWhomLive());
        dto.setSchool(personal.getSchool());
        dto.setFamilyComplaints(personal.getFamilyComplaints());

        return dto;
    }

    private MedicalHistoryResponseDto mapperMedicalHistory(PersonalDataEntity personal) {
        MedicalHistoryResponseDto dto = new MedicalHistoryResponseDto();

        dto.setId(personal.getMedicalHistory().getId());
        dto.setAllergy(personal.getMedicalHistory().getAllergy());
        dto.setMedication(personal.getMedicalHistory().getMedication());
        dto.setSurgeryOrHospitalized(personal.getMedicalHistory().getSurgeryOrHospitalized());
        dto.setProfessionalsWhoAccompany(personal.getMedicalHistory().getProfessionalsWhoAccompany());
        dto.setAnyDiagnosis(personal.getMedicalHistory().getAnyDiagnosis());
        dto.setRegularMedicalFollowUp(personal.getMedicalHistory().getRegularMedicalFollowUp());

        return dto;
    }

    private PregnancyBirthResponseDto mapperPregnancyBirth(PersonalDataEntity personal) {
        PregnancyBirthResponseDto dto = new PregnancyBirthResponseDto();

        dto.setId(personal.getPregnancyBirth().getId());
        dto.setHowWasThePregnancy(personal.getPregnancyBirth().getHowWasThePregnancy());
        dto.setHowWasTheBirth(personal.getPregnancyBirth().getHowWasTheBirth());
        dto.setApgar(personal.getPregnancyBirth().getApgar());
        dto.setBreastfeedingDifficulties(personal.getPregnancyBirth().getBreastfeedingDifficulties());

        return dto;
    }

    private DevelopmentDataResponseDto mapperDevelopmentData(PersonalDataEntity personal) {
        DevelopmentDataResponseDto dto = new DevelopmentDataResponseDto();

        dto.setId(personal.getDevelopmentData().getId());
        dto.setWhatIsSleepLike(personal.getDevelopmentData().getWhatIsSleepLike());
        dto.setHeWasFussyBabyHeCriedLot(personal.getDevelopmentData().getHeWasFussyBabyHeCriedLot());
        dto.setCervicalControl(personal.getDevelopmentData().getCervicalControl());
        dto.setProneStay(personal.getDevelopmentData().getProneStay());
        dto.setRoll(personal.getDevelopmentData().getRoll());
        dto.setSit(personal.getDevelopmentData().getSit());
        dto.setCrawl(personal.getDevelopmentData().getCrawl());
        dto.setWalkingWithoutSupport(personal.getDevelopmentData().getWalkingWithoutSupport());
        dto.setExploreObjectsWithYourMouth(personal.getDevelopmentData().getExploreObjectsWithYourMouth());
        dto.setCanCommunicateEffectively(personal.getDevelopmentData().getCanCommunicateEffectively());

        return dto;
    }

    private FoodResponseDto mapperFood(PersonalDataEntity personal) {
        FoodResponseDto dto = new FoodResponseDto();

        dto.setId(personal.getFood().getId());
        dto.setHowWasFoodIntroduction(personal.getFood().getHowWasFoodIntroduction());
        dto.setChokingOnFoodOrLiquids(personal.getFood().getChokingOnFoodOrLiquids());
        dto.setFeaturesSelectivity(personal.getFood().getFeaturesSelectivity());
        dto.setChildCanRemainSeatedEat(personal.getFood().getChildCanRemainSeatedEat());

        return dto;
    }

    private UnfurlResponseDto mapperUnfurl(PersonalDataEntity personal) {
        UnfurlResponseDto dto = new UnfurlResponseDto();

        dto.setId(personal.getUnfurl().getId());
        dto.setUseDiapers(personal.getUnfurl().getUseDiapers());
        dto.setPottyTrainingCompleted(personal.getUnfurl().getPottyTrainingCompleted());

        return dto;
    }

    private PlayResponseDto mapperPlay(PersonalDataEntity personal) {
        if (personal.getPlay() == null) return null;

        PlayResponseDto dto = new PlayResponseDto();

        dto.setId(personal.getPlay().getId());
        dto.setFavoriteToys(personal.getPlay().getFavoriteToys());
        dto.setHasHyperfocus(personal.getPlay().getHasHyperfocus());

        return dto;
    }

    private DailyLivingActivitiesResponseDto mapperDailyLiving(PersonalDataEntity personal) {
        DailyLivingActivitiesResponseDto dto = new DailyLivingActivitiesResponseDto();

        dto.setId(personal.getDailyLivingActivities().getId());
        dto.setFeeding(personal.getDailyLivingActivities().getFeeding());
        dto.setDressingUndressing(personal.getDailyLivingActivities().getDressingUndressing());
        dto.setBrushYourTeeth(personal.getDailyLivingActivities().getBrushYourTeeth());
        dto.setHaveBath(personal.getDailyLivingActivities().getHaveBath());
        dto.setBathroomUse(personal.getDailyLivingActivities().getBathroomUse());
        dto.setPersonalCleanliness(personal.getDailyLivingActivities().getPersonalCleanliness());

        return dto;
    }

    private SensoryModulationResponseDto mapperSensoryModulation(PersonalDataEntity personal) {
        SensoryModulationResponseDto dto = new SensoryModulationResponseDto();

        dto.setId(personal.getSensoryModulation().getId());
        dto.setSuspendedEquipmentAcceptance(personal.getSensoryModulation().getSuspendedEquipmentAcceptance());
        dto.setVestibularStimulationBehavior(personal.getSensoryModulation().getVestibularStimulationBehavior());
        dto.setBehaviorAfterVestibularStimulation(personal.getSensoryModulation().getBehaviorAfterVestibularStimulation());

        return dto;
    }
}