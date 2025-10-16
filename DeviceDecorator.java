package smarthome;

public abstract class DeviceDecorator implements Device {
    protected final Device inner;

    public DeviceDecorator(Device inner) {
        this.inner = inner;
    }

    @Override public String name() {
        return inner.name();
    }
    @Override public void powerOn() {
        inner.powerOn();
    }
    @Override public void powerOff() {
        inner.powerOff();
    }
    @Override public boolean isOn() {
        return inner.isOn();
    }
    @Override public boolean operate() {
        return inner.operate();
    }
}
