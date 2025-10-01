package Mediator;

public class Alumno extends Usuario {
    public Alumno (ChatMediator chat, String nombre){
        super(chat, nombre);
    }

    public void enviar (String sms){
        System.out.println(nombre +" envia: "+ sms);
        mediator.enviarMensaje(sms,this);
    }
    public void recibir (String sms){
        System.out.println(nombre + " recibiendo "+sms);
    }
}
