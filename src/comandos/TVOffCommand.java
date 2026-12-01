package comandos;

import dispositivos.TV;

public class TVOffCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final TV tv;

    public TVOffCommand(TV tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.off();
    }
}
