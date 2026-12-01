package comandos;

import dispositivos.CeilingFan;

public class CeilingFanMediumCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final CeilingFan ceilingFan;

    public CeilingFanMediumCommand(CeilingFan ceilingFan) {
        this.ceilingFan = ceilingFan;
    }

    @Override
    public void execute() {
        ceilingFan.medium();
    }
}
