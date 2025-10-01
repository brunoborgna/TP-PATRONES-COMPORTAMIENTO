package State;

public interface EstadoInscripcion {
    void cambiarEstado(Inscripcion inscripcion, EstadoInscripcion nuevoEstado);
    String getNombreEstado();
}