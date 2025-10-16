package smarthome;

public class EnergySavingDecorator extends DeviceDecorator {
    public EnergySavingDecorator(Device inner) { super(inner); }

    @Override
    public void powerOn() {
        super.powerOn();
        if (inner instanceof EcoCapable eco) eco.enableEcoMode();
    }

    @Override
    public boolean operate() {
        if (inner instanceof EcoCapable eco) eco.enableEcoMode();
        System.out.println("EnergySaving applied to " + name());
        return super.operate();
    }


}
