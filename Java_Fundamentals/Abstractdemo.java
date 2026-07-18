package Java_Fundamentals;

abstract class Animal{

    abstract void Sound();

    void eating(){
        System.out.println("Animal is Eating");
    }
    static class Dog extends Animal{
        void Sound(){
            System.out.println("Dog Barks");
        }
        void Running(){
            System.out.println("Dog is Running");
        }
    }

}

public class Abstractdemo {
    public static void main(String[] args) {
        Animal a = new Animal.Dog();
        a.Sound();
        a.eating();
        Animal.Dog d1 = new Animal.Dog();
        d1.Running();
         // This line will cause a compilation error because the method 'running' is not defined in the Animal class.
    }
    
}
