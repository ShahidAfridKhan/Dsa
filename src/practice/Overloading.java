package practice;

public class Overloading {
    int add(int a,int b){
        return a+b;
    }
    int sub(int a,int b){
        return a-b;
    }
    double sub(double a,double b){
        return a-b;
    }
}
class acc{
    public static void main(String[] args) {
        Overloading a=new Overloading();

        a.add(1,2);
    }
}
