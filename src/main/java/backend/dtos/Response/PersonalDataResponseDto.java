package backend.dtos.Response;

import lombok.Data;

@Data
public class PersonalDataResponseDto {

    private Long id;
    private String childsName;
    private String dateBirth;
    private String parentsName;
    private String withWhomLive;
    private String school;
    private String familyComplaints;
    private boolean active;

}