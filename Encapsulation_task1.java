class Student1{

    private int marks;

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

   
}

class Encapsulation_task1{
    public static void main(String[] args) {
        
        Student1 s1 = new Student();
        s1.setMarks(50);

        System.out.println(s1.getMarks());

    }
}