package comandos;

import dispositivos.Hottub;

public class HottubCirculateCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final Hottub hottub;

    public HottubCirculateCommand(Hottub hottub) {
        this.hottub = hottub;
    }

    @Override
    public void execute() {
        hottub.circulate();
    }
}
