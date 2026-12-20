 class student{
        String name;
        int rollno;
        float marks;
    }

class array_of_objects{
       public static void main(String[] args){

        student s1 = new student();
        s1.name = "Abhi patil";
        s1.marks = 88;
        s1.rollno = 777;

        student s2 = new student();
        s2.name = "omkar";
        s2.marks = 99;
        s2.rollno = 888;

        student s3 = new student();
        s3.name = "dhammma";
        s3.marks = 100;
        s3.rollno = 999;

        student students[] = new student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for(int i=0; i<students.length; i++){
            System.out.println(students[i].name + ": " + students[i].rollno);
        }
        


    }
}