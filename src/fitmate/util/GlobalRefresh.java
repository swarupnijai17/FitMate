package fitmate.util;

import java.util.ArrayList;
import java.util.List;

public class GlobalRefresh {

    private static final List<Runnable> listeners = new ArrayList<>();

    public static void register(Runnable r) {
    if (!listeners.contains(r)) {
        listeners.add(r);
    }
}
    public static void triggerRefresh() {

    javax.swing.SwingUtilities.invokeLater(() -> {
        for (Runnable r : listeners) {
            r.run();
        }
    });
}
    }
