package backend.dtos.Request;

import lombok.Data;

@Data
public class PersonalDataRequestDto {

    private String childsName;
    private String dateBirth;
    private String parentsName;
    private String withWhomLive;
    private String school;
    private String familyComplaints;
    private boolean active;

}