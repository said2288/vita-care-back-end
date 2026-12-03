package backend.dtos.Request;

import lombok.Data;

@Data
public class PatientRequestDto {

    private PersonalDataRequestDto personalData;
    private MedicalHistoryRequestDto medicalHistory;
    private PregnancyBirthRequestDto pregnancyBirth;
    private DevelopmentDataRequestDto developmentData;
    private FoodRequestDto food;
    private UnfurlRequestDto unfurl;
    private PlayRequestDto play;
    private DailyLivingActivitiesRequestDto dailyLivingActivities;
    private SensoryModulationRequestDto sensoryModulation;

}