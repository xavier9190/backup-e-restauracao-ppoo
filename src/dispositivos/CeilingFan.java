package dispositivos;

import java.io.Serializable;

public class CeilingFan implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final int HIGH = 3;
    public static final int MEDIUM = 2;
    public static final int LOW = 1;
    public static final int OFF = 0;

    private final String local;
    private int speed;

    public CeilingFan(String local) {
        this.local = local;
        this.speed = OFF;
    }

    public void high() {
        this.speed = HIGH;
        System.out.println("Ventilador de teto (" + local + ") na velocidade ALTA.");
    }

    public void medium() {
        this.speed = MEDIUM;
        System.out.println("Ventilador de teto (" + local + ") na velocidade MEDIA.");
    }

    public void low() {
        this.speed = LOW;
        System.out.println("Ventilador de teto (" + local + ") na velocidade BAIXA.");
    }

    public void off() {
        this.speed = OFF;
        System.out.println("Ventilador de teto (" + local + ") desligado.");
    }

    public int getSpeed() {
        return speed;
    }
}
