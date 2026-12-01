package comandos;

import dispositivos.SecurityControl;

public class SecurityControlArmCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final SecurityControl securityControl;

    public SecurityControlArmCommand(SecurityControl securityControl) {
        this.securityControl = securityControl;
    }

    @Override
    public void execute() {
        securityControl.arm();
    }
}
