package dispositivos;

import java.io.Serializable;

public class Sound implements Serializable {

    private static final long serialVersionUID = 1L;
    private final String local;
    private int volume;

    public Sound(String local) {
        this.local = local;
    }

    public void on() {
        System.out.println("Som (" + local + ") ligado.");
    }

    public void off() {
        System.out.println("Som (" + local + ") desligado.");
    }

    public void setCd() {
        System.out.println("Som (" + local + ") configurado para CD.");
    }

    public void setDvd() {
        System.out.println("Som (" + local + ") configurado para DVD.");
    }

    public void setRadio() {
        System.out.println("Som (" + local + ") configurado para Radio.");
    }

    public void setVolume(int volume) {
        this.volume = volume;
        System.out.println("Som (" + local + ") volume ajustado para " + this.volume + ".");
    }
}
