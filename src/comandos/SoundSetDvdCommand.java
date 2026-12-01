package comandos;

import dispositivos.Sound;

public class SoundSetDvdCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final Sound sound;

    public SoundSetDvdCommand(Sound sound) {
        this.sound = sound;
    }

    @Override
    public void execute() {
        sound.setDvd();
    }
}
