package practice;

public class Employee {

    private double salary;

    public void setsalary(double salary){
        this.salary=salary;
    }
    public double getsalary(){
        return salary;
    }
}
class access{
    public static void main(String[] args) {
        Employee e=new Employee();
        e.setsalary(500000.0);
        System.out.println(e.getsalary());
    }
}
