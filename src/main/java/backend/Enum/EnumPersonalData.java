package backend.Enum;

public enum EnumPersonalData {

    CREATED_PATIENT("Paciente criado com sucesso",true),
    PATIENT_NOT_CREATED("Paciente já existente", true),
    NOT_PATIENTS("Não há pacientes para exibir", false),
    DISABLED_PATIENT("Paciente desabilitado com sucesso", false);

    private final String description;
    private final boolean active;

    EnumPersonalData(String description, boolean active) {
        this.description = description;
        this.active = active;
    }

    public String getDescription() {
        return description;
    }

    public boolean getActive() {
        return active;
    }
}
