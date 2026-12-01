package comandos;

import dispositivos.Hottub;

public class HottubSetTemperatureCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final Hottub hottub;
    private final int temperature;

    public HottubSetTemperatureCommand(Hottub hottub, int temperature) {
        this.hottub = hottub;
        this.temperature = temperature;
    }

    @Override
    public void execute() {
        hottub.setTemperature(temperature);
    }
}
