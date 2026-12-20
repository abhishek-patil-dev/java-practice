class Employee{
   private String name;
    private double basesalary;

    public Employee(String n , double salary){
        this.name = n;
        this.basesalary = salary;
    }

    public double calculateSalary(){
        return basesalary;
    }
    public String getName(){
        return name;
    }

    public double getBaseSalary(){
        return basesalary;
    }
}

class Developer extends Employee{

   private double bonus;

    public Developer(double bonus , String n , double salary){
        super(n , salary);
        this.bonus = bonus;
    }
    public double calculateSalary(){
        return getBaseSalary() + bonus;
    }
}

class Combine_Problem{
    public static void main(String[] args) {

        
        Employee[] emp = new Employee[3];

        emp[0] = new Employee("Abhi Patil" , 40000);
        emp[1] = new Developer(45000 , "om" , 10000);
        emp[2] = new Developer(5000 , " Sneha " , 30000);

        for(int i=0; i<=emp.length; i++){

         double salary = emp[i].calculateSalary();

         System.out.println("Name: " + emp[i].getName());
         System.out.println("Salary: " + salary);
         if(salary > 50000){
            System.out.println("High Paid Employee");

         }

         System.out.println("-----------");
        }

        
        
        
    }

}