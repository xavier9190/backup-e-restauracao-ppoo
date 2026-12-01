package dispositivos;

import java.io.Serializable;

public class TV implements Serializable {

    private static final long serialVersionUID = 1L;
    private final String local;
    private int channel;
    private int volume;

    public TV(String local) {
        this.local = local;
    }

    public void on() {
        System.out.println("TV (" + local + ") ligada.");
    }

    public void off() {
        System.out.println("TV (" + local + ") desligada.");
    }

    public void setInputChannel(int channel) {
        this.channel = channel;
        System.out.println("TV (" + local + ") canal ajustado para " + this.channel + ".");
    }

    public void setVolume(int volume) {
        this.volume = volume;
        System.out.println("TV (" + local + ") volume ajustado para " + this.volume + ".");
    }
}
