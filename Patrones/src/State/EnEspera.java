package State;

public class EnEspera implements EstadoInscripcion {
    @Override
    public void cambiarEstado(Inscripcion inscripcion, EstadoInscripcion nuevoEstado) {
        System.out.println("Cambiando estado de EN ESPERA a " + nuevoEstado.getNombreEstado());
        inscripcion.setEstado(nuevoEstado);
    }

    @Override
    public String getNombreEstado() {
        return "En Espera";
    }
}