package smarthome;

public interface Device {
    String name();
    void powerOn();
    void powerOff();
    boolean isOn();
    boolean operate();
}
