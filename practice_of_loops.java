

//     public int add(int n1 , int n2){
//         return n1 + n2;
//     }
// }

// class Ex
// {
//     public void PlayCricket(){
//         System.out.println("Play Cricket");
//     }

//     public String GiveAPen(int cost){
//         if(cost>= 10)
 
//             return "Pen";
//         else 

//         return "Nothing";
        
// }
// }


// method overloading.................
// class Method{

//     public int add(int n1 , int n2){
//         return n1 + n2;
//     }

//     public int add(int n1 , int n2 , int n3){
//         return n1 - n2 + n3;
//     }

//     public double add(int n1 , int n2 , int n3 , int n4){
//         return n1 - n2 + n3 * n4;
//     }

// }

//MEthod Overriding..............
// class A{

//     public int add(int n1 , int n2){
       
//         return n1 - n2;
//     }

    
// }
// class B extends A{

//     public int add(int n1 , int n2){
//         return n1 + n2;
        
//     }
// }

// class Student{
//     int roll;
//     String name;
//     float marks;
// }

class Human{
     private String name;
    private int age;
    String name1;

    public void setName(String name){
        this.name = name;

    }

    public String getName(){
        return name;
    }

    public void setAge(int age){
        this.age = age;

    }

    public int getAge(){
        return age;
    }



}

class Student{
    private String name;
    private float marks;

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setMarks(float marks){
        this.marks = marks;

    }

    public float getMarks(){
        return marks;

    }



}

class BankAcc{
     private String accountHolder;
     private int balance;

     public void setName(String name){
        this.accountHolder = name;

     }

     public String getName(){
        return accountHolder;
     }


     public void setBalance(int balance){
        if(balance > 0){
        this.balance = balance;
        }
        else{
            System.out.println("Invalid balance");
        }

     }

     public int getBalance(){
        return balance;
     }
}

class Employee{
    private String name;
    private int salary;

public void setSalary(int salary){
    if(salary <= 10000)
    {
        System.out.println("Salary is too low");
    }
    else if(salary>=100000){
        System.out.println("Salary is tooo high");
    }
    else{
        this.salary = salary;
    }
}

public int getSalary(){
    return salary;
}

public void setName(String name){
    this.name = name;
}

public String getName(){

    return name;
}
}






class practice_of_loops{
    public static void main(String[] args) {



        

         // Encapsulation_task

         Employee e1 = new Employee();
         e1.setName("Rutuja");
         e1.setSalary(9000);

         Employee e2 = new Employee();
         e2.setName("Abhi");
         e2.setSalary(90000);

         Employee e3 = new Employee();
         e3.setName("Gopya");
         e3.setSalary(80000);

         System.out.println( e1.getName() + " : " + e1.getSalary());
         System.out.println();

         System.out.println(e2.getName() + " : " + e2.getSalary());
         System.out.println();

         System.out.println(e3.getName() + " : " + e3.getSalary());
         System.out.println();





         BankAcc ba = new BankAcc();
         ba.setName("Abhishek");
         ba.setBalance(-5000);

         System.out.println(ba.getName() + " : " + ba.getBalance());
         
         Student s1 = new Student();

         s1.setName("Ruturaj");
         s1.setMarks(85.50f);

         System.out.println(s1.getName() + " : " + s1.getMarks());



         Human H1 = new Human();
         H1.setName("Patil");
         H1.setAge(19);

         System.out.println(H1.getName() + " : " + H1.getAge());
         
          






        //Array of Student 

        // Student s1 = new Student();
        // s1.name = "Abhi";
        // s1.roll = 7;
        // s1.marks = 81.50f;

        // Student s2 = new Student();
        // s2.name = "Om";
        // s2.roll = 8;
        // s2.marks = 99.99f;

        // Student s3 = new Student();
        // s3.name = "sambha";
        // s3.roll = 9;
        // s3.marks = 88.52f;

        // Student students[] = new Student[3];
        // students[0] = s1;
        // students[1] = s2;
        // students[2] = s3;
         

         //for each or enhanced for loop
        // for(Student stud : students){
        //     System.out.println(stud.name + " : " + stud.marks);
        // }
         

         //for loop
        // for(int j=0; j<students.length; j++){
        //     System.out.println(students[j].name + " : " + students[j].marks);
        // }
         

         //Do while loop 
        // int i=0;

        // do{
        //     System.out.println(students[i].name + " : " + students[i].marks );
        //     i++;

        // }while(i<students.length);

        //while loop
        // int k =0;

        // while(k<students.length){
        //     System.out.println(students[k].name + " : " + students[k].marks);
        //     k++;
        // }




       // Jagged Array


    //    int arr[][] = new int [4][3];

    //    arr[0] = new int [3];
    //    arr[1] = new int [4];
    //    arr[2] = new int [5];
    //    arr[3] = new int [6];
       

    //    for(int i=0; i<4; i++){
    //     for(int j=0; j<3; j++){
    //         arr[i][j] = (int)(Math.random()*10);
    //     }
    //    }
       
    //    for(int n[]: arr){
    //     for(int m: n){
    //         System.out.print(m + "   ");
    //     }
    //     System.out.println();
    //    }

        //Array

//         int nums[][]= new int[4][5];

//         for(int i=0; i<4; i++){
//             for(int j=0; j<5; j++){

//             nums[i] [j]= (int)(Math.random()*10);
            
//             }

//         }
        
//         for(int i=0; i<4; i++){
//             for(int j=0; j<5; j++){
//                 System.out.print(nums[i][j] + "   ");
//             }
//             System.out.println();
//         }
// System.out.println();


//         for(int a[]: nums){
//             for(int b:a){
//                 System.out.print(b  + " ");

//             }
//             System.out.println();

//         }






        //Method Overriding...............

    //     A obj1 = new B();
    //    int r = obj1.add(10,20);
    //    System.out.println(r);





      //Method overloading.................
    //     Method M = new Method();
    //    int sum = M.add(5, 10);
    //    int div = M.add(5 , 10 , 40);
    //    double Multi = M.add(2,3,4,5);
    //    System.out.println("Sum of two digits : " + sum);
    //    System.out.println("Div of two digits : " + div); 
    //    System.out.println("Multiplication of num: " + Multi);
        

        // //Loops Pattern
        // int n = 5;
        // int i = 1;

        // while(i<=n){
        
        //     int j = 1;
        //     while(j<=n-i){
        //         System.out.print(" ");
        //         j++;
        //     }
        

        //     int k = 1;
        //     while(k<=2*i-1){
        //         System.out.print('%');
        //         k++;
        //     }
        //     i++;
        //     System.out.println();
        
        
        // }

        // for(int a = 1; a<=n-1; a++){
        //     for(int b=1; b<=a; b++){
        //         System.out.print(" ");
        
        //     }
        //     for(int c=1; c<=2*(n-a)-a; c++){
        //         System.out.print('%');
        
        //     }
        //     System.out.println();
        
        // }
       
       //class And Object

    //    int num1 = 10;
    //    int num2 = 20;

    //    Calculator calc = new Calculator();
    //    int result = calc.add(200 , 400);
    //    System.out.println(result);


    // Ex obj = new Ex();

    // obj.PlayCricket();

    // String result = obj.GiveAPen(9);

    // System.out.println(result);

    
     
    //  String 

    // String name = new String("Abhishek");

    // System.out.println(name);

    // System.out.println(name.concat (" Taur"));


    // StringBuffer sb = new StringBuffer("Abhi ");
    // System.out.println(sb);

    // sb.append(" Taur");

    // System.out.println(sb);

    // sb.insert(5 ," Java ");
    // System.out.println(sb);

    
    //   System.out.println(sb.charAt(14));


    //   StringBuilder sd = new StringBuilder("Ruturaj");
    //   sd.append(" Gaikwad");
    //   System.out.println(sd);

    //   sd.delete(4 , 7);
    //   System.out.println(sd);

    //   System.out.println(sd.length());

   





      








        
            
    }
}