package Java_Fundatmentals;
class Bird {
    void fly() {
        System.out.println("Bird is flying");
    }
}
class Car extends Bird {
    void drive() {
        System.out.println("driving");
    }
}
public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.drive();  
    }
}
