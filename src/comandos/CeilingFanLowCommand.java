package comandos;

import dispositivos.CeilingFan;

public class CeilingFanLowCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final CeilingFan ceilingFan;

    public CeilingFanLowCommand(CeilingFan ceilingFan) {
        this.ceilingFan = ceilingFan;
    }

    @Override
    public void execute() {
        ceilingFan.low();
    }
}
