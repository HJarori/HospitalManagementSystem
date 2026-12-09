package Modern_Java;
import java.util.function.*;
public class predi {
    public static void main(String[] args) {
        Predicate<Integer> p1=n-> n%2==0;
        System.out.println(p1.test(10));
    }
}
