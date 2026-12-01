package comandos;

import dispositivos.Hottub;

public class HottubJetsOffCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final Hottub hottub;

    public HottubJetsOffCommand(Hottub hottub) {
        this.hottub = hottub;
    }

    @Override
    public void execute() {
        hottub.jetsOff();
    }
}
