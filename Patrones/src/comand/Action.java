package comand;

public class Action {
    Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void accionarMetodo() {
        this.command.execute();
    }
}
