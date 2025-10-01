package chainOfResponsibility;


public class Coordinador extends Handler {

    @Override
    protected boolean procesarSolicitud(String solicitud, Complejidad complejidad) {
        if (complejidad.getDescripcion().equalsIgnoreCase("intermedio")) {
            System.out.println("El coordinador resolvió la solicitud de: " + solicitud);
            return true;
        }
        return false;
    }
}

