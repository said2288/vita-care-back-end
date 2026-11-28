package backend.dtos.Response;

import lombok.Data;

@Data
public class MedicalHistoryResponseDto {

    private Long id;
    private String allergy;
    private String medication;
    private String surgeryOrHospitalized;
    private String professionalsWhoAccompany;
    private String anyDiagnosis;
    private String regularMedicalFollowUp;

}