class student{
    String name;
    int marks;

    String getgrade(){
        if(marks > 90){
            return "A+";
        }
        else if(marks > 80){
            return "A";
        }
        else if(marks > 70){
            return "B";
        }
        else if(marks > 60){
            return "C";
        }
        else{
            return "D";
        }
    }
    //paramiterised constructor use
   student(String name , int marks ){
    this.name = name;
    this.marks = marks;
   }

}
class Arr_Object_Constructor{
    public static void main(String[] args) {
        
       student s1 = new student("Abhi" , 50);
       student s2 = new student("om" , 95);
       student s3 = new student("vijya" , 75);
       student s4 = new student("pavan" , 65);
       student s5 = new student("dhamma" , 85);
        student students[] = new student[5];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;
        students[3] = s4;
        students[4] = s5;

        for(int i=0; i<students.length; i++){
            String G = students[i].getgrade();
            System.out.println(students[i].name + " : " + students[i].marks + " : " + G);
        }







    }
}
