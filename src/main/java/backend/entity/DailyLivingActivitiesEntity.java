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
public class DailyLivingActivitiesEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    // Alimentar-se - Campo vem preenchido do frontend fixo por uma das opções:
    // Independente ou Semi independente ou Dependente
    @NotBlank(message = "Feeding may not be empty or null")
    private String feeding;

    // Vestir-se/despir-se - Campo vem preenchido do frontend fixo por uma das opções:
    // Independente ou Semi independente ou Dependente
    @NotBlank(message = "Dressing/undressing may not be empty or null")
    private String dressingUndressing;

    // Escovar os dentes - Campo vem preenchido do frontend fixo por uma das opções:
    // Independente ou Semi independente ou Dependente
    @NotBlank(message = "Brush your teeth may not be empty or null")
    private String brushYourTeeth;

    // Tomar banho - Campo vem preenchido do frontend fixo por uma das opções:
    // Independente ou Semi independente ou Dependente
    @NotBlank(message = "Have a bath may not be empty or null")
    private String haveBath;

    // Uso do Banheiro - Campo vem preenchido do frontend fixo por uma das opções:
    // Independente ou Semi independente ou Dependente
    @NotBlank(message = "Bathroom Use may not be empty or null")
    private String bathroomUse;

    // Asseio pessoal: Resistência ou irritabilidade excessivas para pentear e cortar cabelos, cortar unhas, lavar ou limpar o rosto, lavar as mãos
    @NotBlank(message = "Personal cleanliness: Excessive resistance or irritability when combing and cutting hair, cutting nails, washing or cleaning the face, washing hands may not be empty or null")
    private String personalCleanliness;

    @OneToOne
    @JoinColumn(name = "personalData_id")
    private PersonalDataEntity personalDataDailyLivingActivities;
}
