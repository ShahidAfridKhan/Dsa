package practice;

abstract class Vehicle {
    abstract void start();

    void stop(){
        System.out.println("vehicle Stopped");
    }
}
class Car extends Vehicle{
    void start(){
        System.out.println("this  si the vehicle");
    }
    void what(){
        System.out.println("This the class");
    }
}
