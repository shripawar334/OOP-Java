public class Oop {
    public static void main(String[] args) {
        // dog d=new dog();
        // d.bark();
        // d.eat();
        // d.sleep();
        // d.walk();
        lab l=new lab();
        l.sleep();
        
    }
}
 class Animal{
    void eat(){
        System.out.println("eating...");
    }
    void sleep(){
        System.out.println("sleeping...");
    }
    void walk(){
        System.out.println("walking...");
    }
}
class dog extends Animal{
    void bark(){
        System.out.println("barking...");
    }
    void eat(){
        System.out.println("eating bread...");
    }   
    

}
class lab extends dog{
    void eat(){
        System.out.println("eating dog food...");
    }
}