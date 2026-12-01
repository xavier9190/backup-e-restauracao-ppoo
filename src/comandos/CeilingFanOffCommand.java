package comandos;

import dispositivos.CeilingFan;

public class CeilingFanOffCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final CeilingFan ceilingFan;

    public CeilingFanOffCommand(CeilingFan ceilingFan) {
        this.ceilingFan = ceilingFan;
    }

    @Override
    public void execute() {
        ceilingFan.off();
    }
}
