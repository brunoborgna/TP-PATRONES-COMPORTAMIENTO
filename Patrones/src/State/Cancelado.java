package State;

public class Cancelado implements EstadoInscripcion {
    @Override
    public void cambiarEstado(Inscripcion inscripcion, EstadoInscripcion nuevoEstado) {
        System.out.println("Cambiando estado de CANCELADO a " + nuevoEstado.getNombreEstado());
        inscripcion.setEstado(nuevoEstado);
    }

    @Override
    public String getNombreEstado() {
        return "Cancelado";
    }
}