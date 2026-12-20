class Student{
    public void getGrade(int marks){
        System.out.println("General grading System");
    }
}
class CollageStudent extends Student{
    public void getGrade(int marks){
        if(marks >= 75){
            System.out.println("Distinction: " + marks);
        }
        else if(marks >= 60){
            System.out.println("First Class: " + marks);
        }
        else{
            System.out.println("Pass:        " + marks);
        }
    }
}

class Method_Overriding4{
    public static void main(String[] args) {
        
        CollageStudent cs = new CollageStudent();
        cs.getGrade(80);
        cs.getGrade(65);
        cs.getGrade(35);
    }
}