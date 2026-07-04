package Java_Fundatmentals;
class Sample {
    private int id;
    Sample() {
        id = 101;
        System.out.println("Default constructor, With ID: " + id);
    }
    Sample(int no) {
        id = no;
        System.out.println("Parameterized constructor, With ID: " + id);
    }
}

public class ConstDemo {
    public static void main(String[] args) {
        Sample s1 = new Sample();
        Sample s2 = new Sample(102);
    }
    
}
