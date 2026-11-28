package backend.dtos.Request;

import lombok.Data;

@Data
public class MedicalHistoryRequestDto {

    private String allergy;
    private String medication;
    private String surgeryOrHospitalized;
    private String professionalsWhoAccompany;
    private String anyDiagnosis;
    private String regularMedicalFollowUp;

}