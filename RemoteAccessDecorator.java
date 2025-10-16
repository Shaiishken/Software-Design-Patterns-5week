package smarthome;

import java.util.ArrayDeque;
import java.util.Queue;

public class RemoteAccessDecorator extends DeviceDecorator {
    private final Queue<Runnable> queue = new ArrayDeque<>();

    public RemoteAccessDecorator(Device inner) { super(inner); }

    public void schedule(Runnable cmd) {
        queue.offer(cmd);
        System.out.println("Remote queued for " + name());
    }

    @Override
    public boolean operate() {
        while (!queue.isEmpty()) {
            try { queue.poll().run(); }
            catch (Exception e) { System.out.println("Remote error: " + e.getMessage()); }
        }
        System.out.println("Remote sync for " + name());
        return super.operate();
    }


}
