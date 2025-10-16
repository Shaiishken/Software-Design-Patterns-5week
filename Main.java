package smarthome;

public class Main {
    public static void main(String[] args) {
        Device light = new Light();
        Device music = new MusicSystem();
        Device thermostat = new Thermostat();
        Device camera = new SecurityCamera();

        light = new RemoteAccessDecorator(new EnergySavingDecorator(new VoiceControlDecorator(light)));
        music = new RemoteAccessDecorator(new EnergySavingDecorator(music));
        thermostat = new EnergySavingDecorator(new VoiceControlDecorator(thermostat));
        camera = new RemoteAccessDecorator(camera);

        AutoSystem autosystem = new AutoSystem(light, music, thermostat, camera);

        autosystem.interactiveControl();
    }
}