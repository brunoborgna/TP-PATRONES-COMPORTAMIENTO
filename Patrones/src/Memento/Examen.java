package Memento;

public class Examen {
    public String respuesta="";

    public void responder (String texto){
        respuesta += texto;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public Memento save(){
        return new Memento(respuesta);
    }
    public void restore (Memento m){
        respuesta = m.getEstado();
    }
}
