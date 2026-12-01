package comandos;

import dispositivos.TV;

public class TVSetVolumeCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final TV tv;
    private final int volume;

    public TVSetVolumeCommand(TV tv, int volume) {
        this.tv = tv;
        this.volume = volume;
    }

    @Override
    public void execute() {
        tv.setVolume(volume);
    }
}
