package Java_Fundamentals;
class Mythread extends Thread implements Runnable {
    public void run() {
        for(int i = 0; i <= 5; i++)
        System.out.println("my thread is running" +Thread.currentThread().getName());
    }
}

public class TestThread {
    public static void main(String args[]) {
        Mythread t1 = new Mythread();
        
        t1.setName("My thread1");
        t1.start();
        for(int i = 0; i <= 5; i++)
        System.out.println("my thread is running" +Thread.currentThread().getName());
    }

    }
    

