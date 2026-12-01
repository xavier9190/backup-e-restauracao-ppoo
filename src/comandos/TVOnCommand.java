package comandos;

import dispositivos.TV;

public class TVOnCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final TV tv;

    public TVOnCommand(TV tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.on();
    }
}
