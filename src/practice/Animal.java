package practice;

public class Animal {
    public void i(){

        System.out.println("Enaincl eating");
    }
}
class Dog extends Animal{
    public void j(){
        System.out.println("Dog");
    }
}
class waht{
    public static void main(String[] args) {
        Dog d=new Dog();
        d.i();
    }
}
