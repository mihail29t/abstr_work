import java.time.LocalDateTime;

public class SmartLogger implements Logger {
    private int callCount = 0;

    @Override
    public void log(String msg) {
        callCount++;
        String level = "INFO";
        if (msg.toLowerCase().contains("error")) {
            level = "ERROR";
        }
        System.out.println(level + "#" + callCount + " [" + LocalDateTime.now() + "] " + msg);
    }
}