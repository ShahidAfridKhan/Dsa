package practice;

public class Calculator {
    int add(int a,int b){
        return a+b;
    }
    int sub(int a,int b){
        return a-b;
    }
    int mul(int a,int b){
        return a*b;
    }
}
class u{
    public static void main(String[] args) {
        Calculator c=new Calculator();
        System.out.println(c.add(1,2));
    }
}
