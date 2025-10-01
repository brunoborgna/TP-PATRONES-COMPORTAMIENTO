package comand;

public class SolicitarCertificado implements Command {
    Cursado cursado;

    public SolicitarCertificado(Cursado cursado) {
        this.cursado = cursado;
    }

    public void execute() {
        this.cursado.solicitarCertificado();
    }
}
