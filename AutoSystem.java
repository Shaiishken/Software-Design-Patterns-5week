package smarthome;

public class AutoSystem {
    private final Device light;
    private final Device music;
    private final Device thermostat;
    private final Device camera;

    public AutoSystem(Device light, Device music, Device thermostat, Device camera) {
        this.light = light;
        this.music = music;
        this.thermostat = thermostat;
        this.camera = camera;
    }

    // --- Режим Party Mode ---
    public void startPartyMode() {
        System.out.println("\n=== startPartyMode ===");
        light.powerOn();
        if (unwrap(light) instanceof Light l) l.setBrightness(80);

        music.powerOn();
        if (unwrap(music) instanceof MusicSystem m) {
            m.setTrack("House Party");
            m.setVolume(75);
        }

        thermostat.powerOn();
        if (unwrap(thermostat) instanceof Thermostat t) t.setTarget(22);

        camera.powerOff();
        light.operate();
        music.operate();
        thermostat.operate();
        camera.operate();
    }

    // --- Режим Night Mode ---
    public void activateNightMode() {
        System.out.println("\n=== activateNightMode ===");
        light.powerOn();
        if (unwrap(light) instanceof Light l) l.setBrightness(20);

        music.powerOn();
        if (unwrap(music) instanceof MusicSystem m) {
            m.setVolume(15);
            m.stop();
        }

        thermostat.powerOn();
        if (unwrap(thermostat) instanceof Thermostat t) t.setTarget(20);

        camera.powerOn();
        if (unwrap(camera) instanceof SecurityCamera c) c.arm();

        light.operate();
        music.operate();
        thermostat.operate();
        camera.operate();
    }

    // --- Покидание дома ---
    public void leaveHome() {
        System.out.println("\n=== leaveHome ===");
        if (unwrap(music) instanceof MusicSystem m) m.stop();

        light.powerOff();
        music.powerOff();
        thermostat.powerOff();
        camera.powerOn();
        if (unwrap(camera) instanceof SecurityCamera c) c.arm();

        light.operate();
        music.operate();
        thermostat.operate();
        camera.operate();
    }

    private Device unwrap(Device d) {
        while (d instanceof DeviceDecorator dec) d = dec.inner;
        return d;
    }

    // --- Управление через меню ---
    public void interactiveControl() {
        System.out.println("\n=== SMART HOME MENU ===");
        while (true) {
            System.out.println("""
                    Выберите действие:
                    1. Включить свет
                    2. Выключить свет
                    3. Включить музыку
                    4. Выключить музыку
                    5. Включить термостат
                    6. Выключить термостат
                    7. Включить камеру
                    8. Выключить камеру
                    9. Активировать Party Mode
                    10. Активировать Night Mode
                    11. Покинуть дом (Leave Home)
                    0. Выйти
                    """);

            System.out.print("Введите номер действия: ");
            String input = new java.util.Scanner(System.in).nextLine().trim();

            switch (input) {
                case "1" -> turnOnDevice(light);
                case "2" -> turnOffDevice(light);
                case "3" -> turnOnDevice(music);
                case "4" -> turnOffDevice(music);
                case "5" -> turnOnDevice(thermostat);
                case "6" -> turnOffDevice(thermostat);
                case "7" -> turnOnDevice(camera);
                case "8" -> turnOffDevice(camera);
                case "9" -> startPartyMode();
                case "10" -> activateNightMode();
                case "11" -> leaveHome();
                case "0" -> { System.out.println("Выход из системы..."); return; }
                default -> System.out.println("❌ Неверный выбор. Попробуйте снова.");
            }
            System.out.println("-----------------------------");
        }
    }

    private void turnOnDevice(Device device) {
        device.powerOn();
        device.operate();
    }

    private void turnOffDevice(Device device) {
        device.powerOff();
        device.operate();
    }


}
