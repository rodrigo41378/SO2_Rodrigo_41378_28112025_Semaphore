import java.time.LocalTime;

public class Log {

    public static void msg(String texto) {
        System.out.println(LocalTime.now() + " - " + texto);
    }
}
