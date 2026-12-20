
class Person{
    String name;
    public void showName(){
        System.out.println("Name: " + name);
    }
}
class Employee extends Person{
    int salary;
    public void showSalary(){
       System.out.println(salary);
    }
}
class Manager extends Employee{
    String department;
    public void showDepartment(){
        System.out.println("Department = " + department);
    }
}


public class Inheritance_Exmp3 {
    public static void main(String[] args){

        Manager obj = new Manager();

        obj.name = "Abhishek PAtil";
        obj.salary = 50000;
        obj.department = "IT";

       obj.showName();
       obj.showSalary();
       obj.showDepartment();
       

    }
}
