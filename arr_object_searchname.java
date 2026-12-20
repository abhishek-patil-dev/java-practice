class student2{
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

    student2(String name , int marks){
        this.name = name;
        this.marks = marks;
    }

    }



class arr_object_searchname{
    public static void main(String[] args) {
        
        boolean found = false;
        String searchname = "Abhi";

        student2 s1 = new student2("Abhi" , 50);
       student2 s2 = new student2("om" , 95);
       student2 s3 = new student2("vijya" , 75);
       student2 s4 = new student2("pavan" , 65);
       student2 s5 = new student2("dhamma" , 85);

        student2 students[] = new student2[5];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;
        students[3] = s4;
        students[4] = s5;

        for(int i=0; i<students.length; i++){
            if(students[i].name.equals(searchname)){
                 found = true;
                 String G = students[i].getgrade();
            System.out.println(students[i].name + ": " + students[i].marks + ": " + G);
            }
            
        }
        if(found == false){
                System.out.println("Student not found");
            }
    }
}