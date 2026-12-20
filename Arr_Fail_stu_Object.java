class Student{
    int marks;
    String name;

    void checkresult(){
        if(marks < 35 ){
            System.out.println("Fail Student: " + name + " :Marks: " + marks);
        }
        else{
            System.out.println("Passed students: " + name + " :MArks: " + marks);
        }
    }
}

class Arr_Fail_stu_Object{
    public static void main(String[] args){

        Student s1 = new Student();
        s1.marks = 34;
        s1.name = "Abhi";

        Student s2 = new Student();
        s2.marks = 90;
        s2.name = "OM"        ;

        Student s3 = new Student();
        s3.marks = 80;
        s3.name = "Vijya";

        Student s4 = new Student();
        s4.marks = 30;
        s4.name = "dhammi";

        Student s5 = new Student();
        s5.marks = 20;
        s5.name = "imaran";

        Student Students[] = new Student[5];
        Students[0] = s1;
        Students[1] = s2;
        Students[2] = s3;
        Students[3] = s4;
        Students[4] = s5;

        for(int i=0; i<=Students.length; i++){

            Students[i].checkresult();

        }
    }
}