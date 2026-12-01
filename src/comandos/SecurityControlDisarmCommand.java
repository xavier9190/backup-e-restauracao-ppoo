package comandos;

import dispositivos.SecurityControl;

public class SecurityControlDisarmCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final SecurityControl securityControl;

    public SecurityControlDisarmCommand(SecurityControl securityControl) {
        this.securityControl = securityControl;
    }

    @Override
    public void execute() {
        securityControl.disarm();
    }
}
