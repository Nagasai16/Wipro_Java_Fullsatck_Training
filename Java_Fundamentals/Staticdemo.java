package Java_Fundamentals;
class StaticDemo {
    static int a;
    static {
        //a = 5;
        System.out.println("Static block initialized");
    }
    public static void main(String[] args){
        //int x=10;
        //System.out.println(x);
        //System.out.println(a);
        System.out.println("Main method executed");
    }
}