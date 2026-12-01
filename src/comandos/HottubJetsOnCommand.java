package comandos;

import dispositivos.Hottub;

public class HottubJetsOnCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final Hottub hottub;

    public HottubJetsOnCommand(Hottub hottub) {
        this.hottub = hottub;
    }

    @Override
    public void execute() {
        hottub.jetsOn();
    }
}
