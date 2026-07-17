package Java_Fundamentals;
class StaticBlockExample {

    StaticBlockExample() {
        System.out.println("Constructor executed.");
    }

    static {
        System.out.println("Static block executed.");
    }

    static void m1() {
        System.out.println("Static method m1 executed.");
    }

    static {
        System.out.println("Static block executed again.");
        m1();
    }

    public static void main(String[] args) {
        System.out.println("Main method executed.");
        StaticBlockExample obj = new StaticBlockExample();
    }
    static {
        System.out.println("Static block executed for the third time.");
    }
}