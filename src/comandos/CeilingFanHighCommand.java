package comandos;

import dispositivos.CeilingFan;

public class CeilingFanHighCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final CeilingFan ceilingFan;

    public CeilingFanHighCommand(CeilingFan ceilingFan) {
        this.ceilingFan = ceilingFan;
    }

    @Override
    public void execute() {
        ceilingFan.high();
    }
}
