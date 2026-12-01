package comandos;

import dispositivos.Light;

public class LightOnCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }
}
