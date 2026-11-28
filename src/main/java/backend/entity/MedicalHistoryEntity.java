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
public class MedicalHistoryEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    // Apresenta alguma alergia?
    @NotBlank(message = "Allergy may not be empty or null")
    private String allergy;

    // Utiliza ou já utilizou alguma medicação?
    @NotBlank(message = "Do you use or have you ever used any medication may not be empty or null")
    private String medication;

    // Cirurgia ou internação
    @NotBlank(message = "Surgery or hospitalized may not be empty or null")
    private String surgeryOrHospitalized;

    // Equipe de profissionais que acompanham a criança
    @NotBlank(message = "Team of professionals who accompany the child may not be empty or null")
    private String professionalsWhoAccompany;

    // Algum diagnóstico
    @NotBlank(message = "Any diagnosis may not be empty or null")
    private String anyDiagnosis;

    // Acompanhamento médico regular
    @NotBlank(message = "Regular medical follow-up may not be empty or null")
    private String regularMedicalFollowUp;

    @OneToOne
    @JoinColumn(name = "personalData_id")
    private PersonalDataEntity personalDataMedicalHistory;
}


