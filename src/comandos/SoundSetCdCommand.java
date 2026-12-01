package comandos;

import dispositivos.Sound;

public class SoundSetCdCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final Sound sound;

    public SoundSetCdCommand(Sound sound) {
        this.sound = sound;
    }

    @Override
    public void execute() {
        sound.setCd();
    }
}
