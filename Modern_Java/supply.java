package Modern_Java;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.function.*;
public class supply {
    public static void main(String[] args) {
        Supplier<Integer> random= ()->new Random().nextInt(100);
        System.out.println(random.get());

        Supplier<String> time = () -> "Current Time: " + LocalDateTime.now();
        System.out.println(time.get());
    }
}

