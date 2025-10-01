package chainOfResponsibility;

public enum Complejidad {
    BASICO("basico"),
    INTERMEDIO("intermedio"),
    EXPERTO("experto");

    private final String descripcion;

    private Complejidad(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return this.descripcion;
    }
}
