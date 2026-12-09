package Modern_Java;
import java.util.function.*;

class stu{
    String name;
    int age;

    stu(String name,int age){
        this.name=name;
        this.age=age;
    }
}
public class consumer {
    public static void main(String[] args) {
        Consumer<stu> dis= s -> {
            System.out.println(s.name);
            System.out.println(s.age);
        };
        
        stu s=new stu("Harshal", 22);
        dis.accept(s);
        
    }
}
