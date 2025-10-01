package comand;

public class AbandonarCursado implements Command {
    Cursado cursado;

    public AbandonarCursado(Cursado cursado) {
        this.cursado = cursado;
    }

    public void execute() {
        this.cursado.abandonarCursado();
    }
}
