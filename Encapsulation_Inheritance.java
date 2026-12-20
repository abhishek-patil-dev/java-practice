class Person{
    private String name;
    private int age;

    public void setName(String n){

        this.name = n;
    }
    public void setAge(int A){
        this.age = A;
    }
    public int getAge(){

        return age;
    }
    public String getName(){

        return name;
    }

}

class Student3 extends Person{
    private int marks;
    
    public void setMarks(int m){
        if(m > 0){
            this.marks = m;
        }
    }

    public int getMarks(){
        return marks;
    }
}

class Encapsulation_Inheritance{
    public static void main(String[] args){

        Student3 s1 = new Student3();
        s1.setName("Abhishek Patil");
        s1.setAge(19);
        s1.setMarks(85);

        System.out.println("Name of Student: " + s1.getName());
        System.out.println("Age of Student: " + s1.getAge());
        System.out.println("Marks of Student: " + s1.getMarks());

        
    }
}