class employee{
    private int id;
    private String name;

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

   employee(int id , String name){
    this.id = id;
    this.name = name;

   }
}

class Encapsulation_task4{
    public static void main(String[] args) {

        employee e1 = new employee(123 , "Abhi");

        System.out.println(e1.getId() + " : " + e1.getName());

        

    }
}