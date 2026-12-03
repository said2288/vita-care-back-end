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
public class SensoryModulationEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    // Campo vem preenchido do frontend com uma das opções:
    // A - Aceita todos os equipamentos
    // B - Rejeita a lycra
    // C - Rejeita o cavalo
    // D - Não aceitou nenhum equipamento
    @NotBlank(message = "Suspended equipment acceptance may not be empty or null")
    private String suspendedEquipmentAcceptance;

    // Campo vem preenchido do frontend conforme a opção selecionada
    // 1 - Segura com força na terapeuta ao ser balançado
    // 2 - Segura na terapeuta/demonstra medo ao retirar os pés do chão
    // 3 - Apresenta náusea ao ser balançado
    // 4 - Busca se balançar mais do que o movimento oferecido pela terapeuta
    // 5 - Apresenta resistência física para não sentar/subir no equipamento
    @NotBlank(message = "Vestibular stimulation behavior may not be empty or null")
    private String vestibularStimulationBehavior;

    private String behaviorAfterVestibularStimulation;

    @OneToOne
    @JoinColumn(name = "personalData_id")
    private PersonalDataEntity personalDataSensoryModulation;
}
