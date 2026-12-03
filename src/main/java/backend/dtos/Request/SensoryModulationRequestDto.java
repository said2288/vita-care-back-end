package backend.dtos.Request;

import lombok.Data;

@Data
public class SensoryModulationRequestDto {

    private String suspendedEquipmentAcceptance;
    private String vestibularStimulationBehavior;
    private String behaviorAfterVestibularStimulation;

}
