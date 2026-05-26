package dev.nickinicoll.ecuadorcomparteproyecto.model.constant;

public enum NewsState {
    BORRADOR("Borrador"),
    PUBLICADO("Publicado");

    private final String visualName;
    NewsState(String visualName) {
        this.visualName = visualName;
    }

    public String getVisualName() {
        return visualName;
    }
}
