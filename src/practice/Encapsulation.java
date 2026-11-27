package practice;

public class Encapsulation {
    private int num;
    private String name;


    public String  getname(){
        return name;
    }

    public void set(String a){
        this.name=a;
    }
}
class d{
    public static void main(String[] args) {
        Encapsulation e=new Encapsulation();

        e.set("shi");

        System.out.println(e.getname());
    }
}
