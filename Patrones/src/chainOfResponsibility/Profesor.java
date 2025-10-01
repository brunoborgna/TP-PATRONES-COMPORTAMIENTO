package chainOfResponsibility;

public class Profesor extends Handler {
    protected boolean procesarSolicitud(String solicitud, Complejidad complejidad) {
        if (complejidad.getDescripcion().equalsIgnoreCase("experto")) {
            System.out.println("El profesor resolvio la solicitud de: " + solicitud);
            return true;
        } else {
            return false;
        }
    }
}
