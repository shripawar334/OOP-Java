public class OOPS{
    public static void main(String[] args) {
        lab b=new lab();
    }
}
abstract class animal{ // abstract class can have abstract and non-abstract methods 
    animal(){
        System.out.println("animal constructor is called");
    }
    void eat(){
        System.out.println("eats");
    }
    abstract void walk();
}

class horse extends animal{
    void walk(){
        System.out.println("horse can walk...");
    }
}

class dog extends animal{
    dog(){
        System.out.println("dog constructor is called");
    }
    void walk(){
        System.out.println("dog can walk...");
    }
}

class lab extends dog{
   lab(){
    System.out.println("lab constructor is called");
   }
}