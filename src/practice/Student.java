package practice;

public class Student {
    int id;
    String name;

    void display(){
        System.out.println(id);
        System.out.println(name);
    }
}
class main{
    public static void main(String[] args) {
        Student s=new Student();

        s.id=12;
        s.name="Shhiad";

        s.display();
    }
}
