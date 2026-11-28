package backend.dtos.Response;

import lombok.Data;

@Data
public class FoodResponseDto {

    private Long id;
    private String howWasFoodIntroduction;
    private String chokingOnFoodOrLiquids;
    private String featuresSelectivity;
    private String childCanRemainSeatedEat;

}