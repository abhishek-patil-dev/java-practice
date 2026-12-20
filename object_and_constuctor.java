
//     private String name;
//     private int marks;


//     public Student(String name , int marks){
//         this.name = name;
//         if(marks >= 0 && marks <=100){
//         this.marks = marks;
//         }
//         else{
//             System.out.println("Invalid marks");
//         }

//     }

//     public int getMarks(){
//         return marks;
//     }

//     public String getName(){
//         return name;
//     }
// }

//class object_and_constuctor{
  //  public static void main(String[] args){


//         Student s = new Student("Abhi" , 80);
//         Student s1 = new Student("OM" , 120);

//         System.out.println(s.getName() + " : " + s.getMarks());
//         System.out.println(s1.getName() + " : " + s1.getMarks());


//     }
// }

// class Employee{

//   private String name;
//   private int salary;

//   public Employee(String name , int salary){
//     this.name = name ;
//     if(salary < 10000){
//       System.out.println("Salary is too low : " ); 
//       this.salary = 10000;
//     } else if(salary > 100000){
//       System.out.println("Salary is too high : ");
//       this.salary = 100000;
//     }
//     else{
//       this.salary = salary;
//     }
//   }

//   public String getName(){
//     return name;
//   }

//   public int getSalary(){
//     return salary;
//   }
// }

// class object_and_constuctor{
//   public static void main(String[] args) {
      
//       Employee e1 = new Employee("Abhi", 5000);
//       Employee e2 = new Employee("Om", 50000);
//       Employee e3 = new Employee("Ravi", 150000);

//       System.out.println(e1.getName() + " : " + e1.getSalary());
//       System.out.println(e2.getName() + " : " + e2.getSalary());
//       System.out.println(e3.getName() + " : " + e3.getSalary());

//   }
// }

// class BankAccount{

//   private String accHolder ;
//   private int balance;

//   public BankAccount(String name , int balance){
//     this.accHolder = name;

//     if(balance < 0){
//       System.out.println("Invalid Balance");
//       this.balance = 0;
//     }
//     else{
//       this.balance = balance;
//     }
//   }

//   public void deposit(int amount){
//     if(amount > 0){
//       balance += amount;
//     }
//     else{
//       System.out.println("Invalid Deposite Amount");
//     }
//   }

//   public void withdraw(int amount){
//     if(amount <= balance){
//       balance -= amount;
//     }
//     else{
//       System.out.println("Insufficient Fund");
//     }
//   }

//   public String getAccountHolder(){
//     return accHolder;
//   }

//   public int getBalance(){
//     return balance;
//   }


// }

// class object_and_constuctor{
//   public static void main(String[] args) {

//     BankAccount b1 = new BankAccount("Abhi", 5000);
//     BankAccount b2 = new BankAccount("Om", -2000);
//     BankAccount b3 = new BankAccount("Ravi", 10000); 

//     b1.deposit(2000);
//     b1.withdraw(1000);
//     b2.deposit(500);
//     b3.withdraw(15000);

//     System.out.println(b1.getAccountHolder() + " : " + b1.getBalance());
//     System.out.println(b2.getAccountHolder() +  " : " + b2.getBalance());
//     System.out.println(b3.getAccountHolder() +  " : " + b3.getBalance());
      
//   }
// }

//  class Library {

//     private String title;
//     private String author;
//     private int availableCopies;

//     public Library(String title, String author, int copies) {

//         this.title = title;
//         this.author = author;

//         if (copies < 0) {
//             System.out.println("Invalid Copies");
//             this.availableCopies = 0;
//         } else {
//             this.availableCopies = copies;
//         }
//     }

//     public void borrowBook() {

//         if (availableCopies > 0) {
//             availableCopies--;
//         } else {
//             System.out.println("Book Not Available");
//         }
//     }

//     public void returnBook() {
//         availableCopies++;
//     }

//     public String getTitle() {
//         return title;
//     }

//     public String getAuthor() {
//         return author;
//     }

//     public int getAvailableCopies() {
//         return availableCopies;
//     }
// }

// class object_and_constuctor {
//     public static void main(String[] args) {

//         Library b1 = new Library("Java", "James Gosling", 2);

//         b1.borrowBook();
//         b1.borrowBook();
//         b1.borrowBook(); // Book Not Available

//         b1.returnBook();

//         System.out.println("Title : " + b1.getTitle());
//         System.out.println("Author : " + b1.getAuthor());
//         System.out.println("Available Copies : " + b1.getAvailableCopies());
//     }
// } 

// Static method and static block 

// class Mobile{
//    String brand;
//   static  String  name ;
//    int price;

//  public static void show2(Mobile obj){

//   System.out.println(obj.brand + " : "  + obj.name + " : " + obj.price + " : ");

// }
// static{
//   name = "phone";
//   System.out.println("In static block");

// }
 
// //  public void show1(){

// //   System.out.println(brand + " : "  + name + " : " + price + " : " );
// //  }
 
 
//   // public void show(){

//   //   System.out.println(obj.brand + " : " + obj.name + " : " + obj.price);
//   // }
// }

// class object_and_constuctor{
//   public static void main(String[] args) {
      
//       Mobile obj = new Mobile();
//       obj.name = "Smartphone";
//       obj.price = 20000;
//       obj.brand = "Samsung";
//       Mobile.name = "Phone";

//        //obj.show(obj);
//        //obj.show1();
//       Mobile.show2(obj);

//   }
// }





/* when we want load class without calling any method or without  craeting any object then 
we use this type */

// class Usestatic{


// static{
//   System.out.println("In static block ");
// }
// }
// class object_and_constuctor{
//   public static void main(String[] args) throws ClassNotFoundException {
//     //Usestatic u = new Usestatic();

//     Class.forName("Usestatic");
      
//   }
// }

//ananymous object creation 
// class A{

//   public void show(){
//     System.out.println("Object created in A");
//   }

//   public void show1(){
//     System.out.println("Object created in B ");
//   }
// }
// class object_and_constuctor{
//   public static void main(String[] args){

//     new A().show();
//     new A().show1();


//   }
// }









