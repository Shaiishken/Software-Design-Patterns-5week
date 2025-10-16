package smarthome;

public class VoiceControlDecorator extends DeviceDecorator {
    private String pendingCommand = null;

    public VoiceControlDecorator(Device inner) { super(inner); }

    public void say(String command) {
        this.pendingCommand = command == null ? null : command.trim().toLowerCase();
        System.out.println("🎙️  Voice: \"" + command + "\" queued for " + name());
    }

    @Override
    public boolean operate() {
        if (pendingCommand != null) {
            switch (pendingCommand) {
                case "on": case "turn on": powerOn(); break;
                case "off": case "turn off": powerOff(); break;
                default: break;
            }
            System.out.println("🎙️  Voice applied to " + name());
            pendingCommand = null;
        }
        return super.operate();
    }


}
