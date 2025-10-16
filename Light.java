package smarthome;

import java.util.Scanner;

public class Light implements Device, EcoCapable {
    private boolean on = false;
    private int brightness = 100;

    @Override
    public String name() { return "Light"; }

    @Override
    public void powerOn() { on = true; System.out.println("[Light] power ON"); }

    @Override
    public void powerOff() { on = false; System.out.println("[Light] power OFF"); }

    @Override
    public boolean isOn() { return on; }

    public void setBrightness(int percent) {
        brightness = Math.max(0, Math.min(100, percent));
        System.out.println("[Light] brightness -> " + brightness + "%");
    }

    @Override
    public boolean operate() {
        if (!on) { System.out.println("[Light] skipped (OFF)"); return false; }
        System.out.println("[Light] glow effect at " + brightness + "%");
        return true;
    }

    @Override
    public void enableEcoMode() {
        if (brightness > 40) {
            setBrightness(40);
            System.out.println("[Light] Eco mode: capped brightness to 40%");
        } else {
            System.out.println("[Light] Eco mode: already efficient");
        }
    }



}
