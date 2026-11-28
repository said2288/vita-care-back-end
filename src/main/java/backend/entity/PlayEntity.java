package backend.entity;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;

import lombok.*;

/**
 *
 * @author mohamad
 */

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class PlayEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    // Quais são os brinquedos/brincadeiras favoritas?
    @NotBlank(message = "Favorite toys/games may not be empty or null")
    private String favoriteToys;

    // Tem hiperfoco?
    @NotBlank(message = "Has hyperfocus may not be empty or null")
    private String hasHyperfocus;

    @OneToOne
    @JoinColumn(name = "personalData_id")
    private PersonalDataEntity personalDataPlay;
}