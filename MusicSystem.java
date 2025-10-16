package smarthome;

import java.util.Scanner;

public class MusicSystem implements Device, EcoCapable {
    private boolean on = false;
    private boolean playing = false;
    private String track = "Lo-Fi Beats";
    private int volume = 60;

    @Override
    public String name() { return "MusicSystem"; }

    @Override
    public void powerOn() { on = true; System.out.println("[Music] power ON"); }

    @Override
    public void powerOff() { on = false; playing = false; System.out.println("[Music] power OFF"); }

    @Override
    public boolean isOn() { return on; }

    public void setTrack(String track) {
        this.track = track;
        System.out.println("[Music] track -> " + track);
    }

    public void setVolume(int v) {
        this.volume = Math.max(0, Math.min(100, v));
        System.out.println("[Music] volume -> " + volume + "%");
    }

    public void play() {
        if (on) {
            playing = true;
            System.out.println("[Music] playing \"" + track + "\" at " + volume + "%");
        }
    }

    public void stop() {
        playing = false;
        System.out.println("[Music] stop");
    }

    @Override
    public boolean operate() {
        if (!on) { System.out.println("[Music] skipped (OFF)"); return false; }
        if (!playing) play(); else System.out.println("[Music] already playing");
        return true;
    }

    @Override
    public void enableEcoMode() {
        if (volume > 35) {
            setVolume(35);
            System.out.println("[Music] Eco mode: volume limited to 35%");
        } else {
            System.out.println("[Music] Eco mode: already quiet");
        }
    }


}
