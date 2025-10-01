
package chainOfResponsibility;

public class Asistente extends Handler {
    @Override
    protected boolean procesarSolicitud(String solicitud, Complejidad complejidad) {
        if (complejidad.getDescripcion().equalsIgnoreCase("basico")) {
            System.out.println("El asistente resolvió la solicitud: " + solicitud);
            return true;
        }
        return false;
    }
}
