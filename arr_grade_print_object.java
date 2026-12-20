class grade{
    String name;
    int marks;
    String grades;

    String getgrade(){
        if(marks >= 90){
            return "A+";
        }
        else if(marks >= 80){
             return " A ";
        }   
        else if(marks >= 70){
             return " B ";
        }   
        else if(marks >= 60){
             return "C";
        }
        else{
             return "D";
       }
    }

}

class arr_grade_print_object{
    public static void main(String[] args){

        grade o1 = new grade();
        o1.name = "om";
        o1.marks = 91;
        o1.grades = "A+";

        grade o2 = new grade();
        o2.name = "abhi";
        o2.marks = 81;
        o2.grades = "A";

        grade o3 = new grade();
        o3.name = "pavan";
        o3.marks = 71;
        o3.grades = "B";

        grade o4 = new grade();
        o4.name = "vijya";
        o4.marks = 61;
        o4.grades = "C";

        grade o5 = new grade();
        o5.name = "laddu";
        o5.marks = 51;
        o5.grades = "D";

        grade gradess[] = new grade[5];
        gradess[0] = o1;
        gradess[1] = o2;
        gradess[2] = o3;
        gradess[3] = o4;
        gradess[4] = o5;


        for(int i=0; i<gradess.length; i++){
            String g = gradess[i].getgrade();
            System.out.println(gradess[i].name + " : " + gradess[i].marks + " : " + g);

       }

        }
    
}