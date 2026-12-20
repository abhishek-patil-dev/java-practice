class Employ{

    private int id;
    private String name;
    private double salary;


//   when we don't use setter method then we have to use constructor
    Employ(int id , String name , double salary){
        this.id = id;
        this.name = name;

        if(salary>=1000){
            this.salary = salary;

        }else{
            System.out.println("Salary must be greater than 10000");
            this.salary = salary;
        }
    }

// behavioral method 
    void increamentsalary(double percent){
        if(salary > 0){
            salary = salary + (salary * percent /100);
        }
    }

    public double getsalary(){
        return salary;
    }

}

class Encapsulation_task8{
    public static void main(String[] args){

        Employ e1 = new Employ(1,"Abhishek Taur " , 20000);
        e1.increamentsalary(10);

        System.out.println("Salary: " + e1.getsalary());

    }
}