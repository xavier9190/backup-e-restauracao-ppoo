package comandos;

import dispositivos.Sound;

public class SoundSetRadioCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final Sound sound;

    public SoundSetRadioCommand(Sound sound) {
        this.sound = sound;
    }

    @Override
    public void execute() {
        sound.setRadio();
    }
}
