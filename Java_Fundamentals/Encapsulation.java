package Java_Fundamentals;
class Demo {
    private int salary;
    void setSalary(int salary) {
        this.salary = salary;
    }
    int getSalary() {
        return salary;
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.setSalary(10000);
        System.out.println("Salary: " + d.getSalary());
    }
}