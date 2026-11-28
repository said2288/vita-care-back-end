package backend.dtos.Request;

import lombok.Data;

@Data
public class DailyLivingActivitiesRequestDto {

    private String feeding;
    private String dressingUndressing;
    private String brushYourTeeth;
    private String haveBath;
    private String bathroomUse;
    private String personalCleanliness;

}