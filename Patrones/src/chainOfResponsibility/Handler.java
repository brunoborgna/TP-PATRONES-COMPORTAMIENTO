
package chainOfResponsibility;

public abstract class Handler {
    private Handler next;
    private Complejidad complejidad;

    public void setNext(Handler next) {
        this.next = next;
    }

    public void handle(String solicitud, Complejidad complejidad) {
        if (!this.procesarSolicitud(solicitud, complejidad) && this.next != null) {
            this.next.handle(solicitud, complejidad);
        }

    }

    protected abstract boolean procesarSolicitud(String var1, Complejidad var2);
}
