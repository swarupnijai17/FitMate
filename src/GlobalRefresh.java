package fitmate_project;

import java.util.ArrayList;
import java.util.List;

public class GlobalRefresh {

    private static final List<Runnable> listeners = new ArrayList<>();

    public static void register(Runnable r) {
        listeners.add(r);
    }

    public static void triggerRefresh() {

        new Thread(() -> {
            try {
                Thread.sleep(2000); // 2 second delay
            } catch (InterruptedException ignored) {}

            for (Runnable r : listeners) {
                r.run();
            }
        }).start();
    }
}
