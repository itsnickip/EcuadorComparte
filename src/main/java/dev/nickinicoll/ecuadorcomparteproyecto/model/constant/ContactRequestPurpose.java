package dev.nickinicoll.ecuadorcomparteproyecto.model.constant;

public enum ContactRequestPurpose {
    SERVICE("Servicio"),
    EDIFICA_PROGRAM("Programa Edifica"),
    SHOWS_AND_CONFERENCES("Conferencias y shows");

    private final String visualName;
    ContactRequestPurpose(String visualName) {
        this.visualName = visualName;
    }

    public String getVisualName() {
        return visualName;
    }
}
