package Java_Fundamentals;
class EvenThread extends Thread {
    public void run() {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println("Even: " + i);
        }
    }
}
class OddThread extends Thread {
    public void run() {
        for (int i = 1; i <= 19; i += 2) {
            System.out.println("Odd: " + i);
        }
    }
}
public class TestThread2 {
    public static void main(String[] args) {
        EvenThread even = new EvenThread();
        OddThread odd = new OddThread();

        try {
            even.start();
            even.join();  
            odd.start();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e);
        }
    }
}
