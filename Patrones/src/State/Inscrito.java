package State;

public class Inscrito implements EstadoInscripcion {
    @Override
    public void cambiarEstado(Inscripcion inscripcion, EstadoInscripcion nuevoEstado) {
        System.out.println("Cambiando estado de INSCRITO a " + nuevoEstado.getNombreEstado());
        inscripcion.setEstado(nuevoEstado);
    }

    @Override
    public String getNombreEstado() {
        return "Inscrito";
    }
}