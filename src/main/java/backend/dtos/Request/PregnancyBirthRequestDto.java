package backend.dtos.Request;

import lombok.Data;

@Data
public class PregnancyBirthRequestDto {

    private String howWasThePregnancy;
    private String howWasTheBirth;
    private String apgar;
    private String breastfeedingDifficulties;

}