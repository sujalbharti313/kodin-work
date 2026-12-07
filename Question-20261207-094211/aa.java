 class Employee{
    void calculateSalary(){
        System.out.println("Employee Salary");
    }
 }
 class FullTimeEmployee extends Employee{
    @Override
    void calculateSalary(){
        System.out.println("Full time salary: 500000");
    }
 }
 class PartTimeEmployee extends Employee{
    @Override
    void calculateSalary(){
        System.out.println("Part - Time salary 100000");
    }
 }
 public class aa{
    public static void main (String [] args){
        Employee e;
        e=new FullTimeEmployee();
        e.calculateSalary();

        e= new PartTimeEmployee();
        e.calculateSalary();
    }
 }