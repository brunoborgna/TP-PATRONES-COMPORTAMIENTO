package State;

public class Inscripcion {
    private EstadoInscripcion estado;

    public Inscripcion(EstadoInscripcion estadoInicial) {
        this.estado = estadoInicial;
    }

    public void cambiarEstado(EstadoInscripcion nuevoEstado) {
        this.estado.cambiarEstado(this, nuevoEstado);
    }

    public EstadoInscripcion getEstado() {
        return estado;
    }

    public void setEstado(EstadoInscripcion estado) {
        this.estado = estado;
    }
}