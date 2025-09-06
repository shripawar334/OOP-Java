public class OOPS{
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student(5);
        // System.out.println(s2.age);
        Student s3=new Student(s2);
        System.out.println(s3.age);
        System.out.println(s2.age);
    }
}

class Student{
    int age;
    String name;
    Student(){
        System.out.println("constructor initialized");// non parameterized constructor  

    }
    Student(int age){
        this.age=age; // parameterized constructor
    }
    Student(int age,String name){
        this.age=age;
        this.name=name;
    }
    Student(Student s2){ // copy constructor- used to copy the values of one object to another object
        this.age=s2.age;
        this.name=s2.name;
    }
}