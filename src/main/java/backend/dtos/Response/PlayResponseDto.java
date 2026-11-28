package backend.dtos.Response;

import lombok.Data;

@Data
public class PlayResponseDto {

    private Long id;
    private String favoriteToys;
    private String hasHyperfocus;

}