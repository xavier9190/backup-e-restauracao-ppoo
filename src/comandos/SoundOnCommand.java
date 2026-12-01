package comandos;

import dispositivos.Sound;

public class SoundOnCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final Sound sound;

    public SoundOnCommand(Sound sound) {
        this.sound = sound;
    }

    @Override
    public void execute() {
        sound.on();
    }
}
