class emp{
    String name;
    int salary;

    void emplo(){
        if(salary > 30000){
        System.out.println(name + " : " + salary);
    }
    }
}

class arr_of_object_employee{
    public static void main(String[] args) {
        
        emp emp1 = new emp();
        emp1.name = "abhi patil";
        emp1.salary = 35000;

        emp emp2 = new emp();
        emp2.name = "omkar";
        emp2.salary = 40000;

        emp emp3 = new emp();
        emp3.name = "ravi";
        emp3.salary = 50000;

        emp emp4 = new emp();
        emp4.name = "kiran";
        emp4.salary = 20000;

        emp emp5 = new emp();
        emp5.name = "navin";
        emp5.salary = 25000;

        emp emps[] = new emp[5];
        emps[0] = emp1;
        emps[1] = emp2;
        emps[2] = emp3;
        emps[3] = emp4;
        emps[4] = emp5;
     
        for(int i=0; i<emps.length; i++){
            emps[i].emplo();
        }

    }
}