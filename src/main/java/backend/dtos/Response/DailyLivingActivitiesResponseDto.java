package backend.dtos.Response;

import lombok.Data;

@Data
public class DailyLivingActivitiesResponseDto {

    private Long id;
    private String feeding;
    private String dressingUndressing;
    private String brushYourTeeth;
    private String haveBath;
    private String bathroomUse;
    private String personalCleanliness;

}