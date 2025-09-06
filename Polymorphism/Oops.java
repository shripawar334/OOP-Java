public class Oops {
    public static void main(String[] args) {
        calc c=new calc();
        c.sum(5,5);
        c.sum((float)6.8,9);//typecast
        dear d=new dear();
        d.eat();
        
        
    }
}
class calc{
    void sum(int a,int b){
        System.out.println(a+b); //compile time polymorphism  // method overloading
    }
    void sum(int a,int b,int c){
        System.out.println(a+b+c);
    }
    void sum(float a,int b){
        System.out.println(a+b);
    }
}

class animal{       // run time polymorphism // method overriding
    void eat(){
        System.out.println("eats anything...");
    }
}
class dear extends animal{
    void eat(){
        System.out.println("eats grass...");
    }
}