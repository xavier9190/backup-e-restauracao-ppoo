package comandos;

import dispositivos.GarageDoor;

public class GarageDoorDownCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final GarageDoor garageDoor;

    public GarageDoorDownCommand(GarageDoor garageDoor) {
        this.garageDoor = garageDoor;
    }

    @Override
    public void execute() {
        garageDoor.down();
    }
}
