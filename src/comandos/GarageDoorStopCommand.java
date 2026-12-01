package comandos;

import dispositivos.GarageDoor;

public class GarageDoorStopCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final GarageDoor garageDoor;

    public GarageDoorStopCommand(GarageDoor garageDoor) {
        this.garageDoor = garageDoor;
    }

    @Override
    public void execute() {
        garageDoor.stop();
    }
}
