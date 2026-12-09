package Modern_Java;
import java.util.function.*;
public class function {
    public static void main(String[] args) {
        Function<Integer,Integer> add=n->n+10;
        Function<Integer,Integer> multi=n->n*2;
        Function<Integer,Integer> res=multi.andThen(add);
        System.out.println(res.apply(10));

        Function<String,Integer> convert= Integer :: parseInt;
        System.out.println(convert.apply("5657"));
    }
}
