package smarthome;

import java.util.Scanner;

public class SecurityCamera implements Device {
    private boolean on = false;
    private boolean recording = false;

    @Override
    public String name() { return "SecurityCamera"; }

    @Override
    public void powerOn() { on = true; System.out.println("[Camera] power ON"); }

    @Override
    public void powerOff() { on = false; recording = false; System.out.println("[Camera] power OFF"); }

    @Override
    public boolean isOn() { return on; }

    public void arm() { if (on) { recording = true; System.out.println("[Camera] armed (recording)"); } }

    public void disarm() { recording = false; System.out.println("[Camera] disarmed"); }

    @Override
    public boolean operate() {
        if (!on) { System.out.println("[Camera] skipped (OFF)"); return false; }
        if (!recording) arm(); else System.out.println("[Camera] already recording");
        return true;
    }


}
