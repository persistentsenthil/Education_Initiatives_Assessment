import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Logger {
    public static void log(String message) {
        try (FileWriter fw = new FileWriter("schedule_log.txt", true);
             PrintWriter out = new PrintWriter(fw)) {
            out.println(message);
        } catch (IOException e) {
           
            e.printStackTrace();
        }
    }
}
