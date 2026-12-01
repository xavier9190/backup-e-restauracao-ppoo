package comandos;

import dispositivos.GarageDoor;

public class GarageDoorUpCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final GarageDoor garageDoor;

    public GarageDoorUpCommand(GarageDoor garageDoor) {
        this.garageDoor = garageDoor;
    }

    @Override
    public void execute() {
        garageDoor.up();
    }
}
