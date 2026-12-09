package Modern_Java;
import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

public class q1 {
    private int id;
    private String name;
    private double salary;

    public q1(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getSalary() {
        return salary;
    }
}

class EmployeeManagementSystem {
    public static void main(String[] args) {
        List<q1> employees = new ArrayList<>();
        employees.add(new q1(1, "A", 55000));
        employees.add(new q1(2, "B", 35000));
        employees.add(new q1(3, "C", 62000));
        employees.add(new q1(4, "D", 28000));
        employees.add(new q1(5, "E", 45000));

        Predicate<q1> highSalary = emp -> emp.getSalary() > 40000;
        Function<q1, String> toUpper = emp -> emp.getName().toUpperCase();
        Consumer<q1> display = emp -> System.out.println("ID: " + emp.getId() + ", Name: " + emp.getName()+ ", Salary: ₹" + emp.getSalary());
        Supplier<String> defaultName = () -> "NEW";

        for (q1 emp : employees) {
            display.accept(emp);
        }
        System.out.println();
        for (q1 emp : employees) {
            if (highSalary.test(emp)) {
                display.accept(emp);
            }
        }
        System.out.println();
        for (q1 emp : employees) {
            System.out.print(toUpper.apply(emp)+" ");
        }
        System.out.println();
        System.out.println("Default Name: " + defaultName.get());
        employees.stream().map(q1::getName).forEach(System.out::print); 
    }
}
