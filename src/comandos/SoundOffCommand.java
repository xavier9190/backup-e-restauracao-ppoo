package comandos;

import dispositivos.Sound;

public class SoundOffCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final Sound sound;

    public SoundOffCommand(Sound sound) {
        this.sound = sound;
    }

    @Override
    public void execute() {
        sound.off();
    }
}
