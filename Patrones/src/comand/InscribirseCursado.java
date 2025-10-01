
package comand;

public class InscribirseCursado implements Command {
    Cursado cursado;

    public InscribirseCursado(Cursado cursado) {
        this.cursado = cursado;
    }

    public void execute() {
        this.cursado.incribirseCursado();
    }
}
