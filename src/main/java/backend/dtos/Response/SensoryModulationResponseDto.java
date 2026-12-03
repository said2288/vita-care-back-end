package backend.dtos.Response;

import lombok.Data;

@Data
public class SensoryModulationResponseDto {

    private Long id;
    private String suspendedEquipmentAcceptance;
    private String vestibularStimulationBehavior;
    private String behaviorAfterVestibularStimulation;

}