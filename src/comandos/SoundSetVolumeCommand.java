package comandos;

import dispositivos.Sound;

public class SoundSetVolumeCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final Sound sound;
    private final int volume;

    public SoundSetVolumeCommand(Sound sound, int volume) {
        this.sound = sound;
        this.volume = volume;
    }

    @Override
    public void execute() {
        sound.setVolume(volume);
    }
}
