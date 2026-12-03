package backend.dtos.Response;

import lombok.Data;

@Data
public class PatientResponseDto {

    private PersonalDataResponseDto personalData;
    private MedicalHistoryResponseDto medicalHistory;
    private PregnancyBirthResponseDto pregnancyBirth;
    private DevelopmentDataResponseDto developmentData;
    private FoodResponseDto food;
    private UnfurlResponseDto unfurl;
    private PlayResponseDto play;
    private DailyLivingActivitiesResponseDto dailyLivingActivities;
    private SensoryModulationResponseDto sensoryModulation;

}