// multiple inheritance is achived using interfaces // keyword=implements
// used to achive 100% abstraction
// we can not create object of interface
// all methods should be public
public class OOPS{ 
    public static void main(String[] args) {
      
            
       
    }
}


interface chessplayer{
    void moves();
    
}
class queen implements chessplayer{
    public void moves(){              
        System.out.println("All Rounder..");
    }
}

class rook implements chessplayer{
    public void moves(){
        System.out.println("left,right,up,down...");
    }
}

class king implements chessplayer{
    public void moves(){
        System.out.println("single step in all direction");
    }
}


// multiple inheritance
interface harbivore{
    void eat();
}
interface carnivore{
    void walk();
}
class dear implements harbivore,carnivore{
    public void eat(){
        System.out.println("eats...");
    }
    public void walk(){
        System.out.println("walks...");
    }
}