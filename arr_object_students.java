class student{
    String name;
    int marks;

    void checkgrade(){
        if(marks >= 75){
            System.out.println(name + ": " + marks + ":" + "Distinction");
        
           }else if(marks>=60){
                System.out.println(name + ": " + marks + ":" + "First class");
            }
            else if(marks>=35){
                System.out.println(name + ": " + marks + ":" + "pass:");
            }
             else{
                System.out.println(name + ": " + marks + ":" + "fail:");
            }
        }
    
}

class arr_object_students{
    public static void main(String[] args) {
        student s1 = new student();
        s1.name = "abhi";
        s1.marks = 77;

        student s2 = new student();
        s2.name = "om";
        s2.marks = 99;

        student s3 = new student();
        s3.name = "vithhal";
        s3.marks = 40;

        student s4 = new student();
        s4.name = "vijay";
        s4.marks = 66;

        student s5 = new student();
        s5.name = "imran";
        s5.marks = 33;

        student students[] = new student[5];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;
        students[3] = s4;
        students[4] = s5;

        for(int i=0; i<students.length; i++){
            students[i].checkgrade();
        }


    }
}