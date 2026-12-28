package practice;

public class Overriding {
    int calc(int a,int b){
        return a+b;
    }

}
class c extends Overriding{
    int calc(int a,int b){
        return a-b;
    }
}
