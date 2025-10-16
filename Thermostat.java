package smarthome;

import java.util.Scanner;

public class Thermostat implements Device, EcoCapable {
    private boolean on = false;
    private int current = 23;
    private int target = 23;
    private boolean eco = false;

    @Override
    public String name() { return "Thermostat"; }

    @Override
    public void powerOn() { on = true; System.out.println("[Thermostat] power ON"); }

    @Override
    public void powerOff() { on = false; System.out.println("[Thermostat] power OFF"); }

    @Override
    public boolean isOn() { return on; }

    public void setTarget(int t) {
        target = t;
        System.out.println("[Thermostat] target -> " + target + "°C");
    }

    public int getTarget() { return target; }

    @Override
    public boolean operate() {
        if (!on) { System.out.println("[Thermostat] skipped (OFF)"); return false; }
        if (current < target) current++;
        else if (current > target) current--;
        System.out.println("[Thermostat] regulating... " + current + "°C -> " + target + "°C" + (eco ? " (eco)" : ""));
        return true;
    }

    @Override
    public void enableEcoMode() {
        eco = true;
        if (target < 20) setTarget(20);
        if (target > 24) setTarget(24);
        System.out.println("[Thermostat] Eco mode enabled");
    }


}
