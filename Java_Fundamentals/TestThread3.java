package Java_Fundamentals;
class HappyBirthday {
    public synchronized void wish(String name) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Happy Birthday I am" + name);
        }
        try {
            Thread.sleep(1000);
        } 
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        
    }
}
class Mythread extends Thread {
    String name;
    HappyBirthday hb;
    Mythread(HappyBirthday hb, String name) {
        this.hb = hb;
        this.name = name;
    }
    @Override
    public void run() {
        hb.wish(name);
    }
}

public class TestThread3 {

    public static void main(String[] args) throws InterruptedException {
        HappyBirthday hb = new HappyBirthday();
        Mythread t1 = new Mythread(hb, "Rahul");
        Mythread t2 = new Mythread(hb, "Arun");
        Mythread t3 = new Mythread(hb, "abc");
        Mythread t4 = new Mythread(hb, "xyz");
        t1.start();
        t1.join();
        t2.start();
        t2.join();
        t3.start();
        t3.join();
        t4.start();
        t4.join();
    }
}