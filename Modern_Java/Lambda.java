package Modern_Java;
public class Lambda {
    public static void main(String[] args) {
        Inter obj=() -> {
            System.out.println("hiii");
        };
        obj.show();
    }
}