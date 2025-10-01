package Mediator;

public class Profesor extends Usuario{
    public Profesor (ChatMediator mediador, String nombre){
        super(mediador, nombre);
    }

    public void enviar (String sms){
        System.out.println(nombre+" envia: "+sms);
        mediator.enviarMensaje(sms, this);
    }
    public void recibir (String sms){
        System.out.println(nombre + " recibe: "+sms);
    }

}
