package Mediator;

public class ChatRoom implements ChatMediator {
    private java.util.List<Usuario> usuarios = new java.util.ArrayList<>();

    public void agregarU(Usuario usuario){
        usuarios.add(usuario);
    }

    public void enviarMensaje (String sms, Usuario usuario){
        for (Usuario u: usuarios){
            if (u != usuario){ //otra persona recibira el mensaje
                u.recibir(sms);
            }
        }
    }
}