package backend.dtos.Response;

import lombok.Data;

@Data
public class PregnancyBirthResponseDto {

    private Long id;
    private String howWasThePregnancy;
    private String howWasTheBirth;
    private String apgar;
    private String breastfeedingDifficulties;

}