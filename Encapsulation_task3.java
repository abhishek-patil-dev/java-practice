class user{
    private String name;
    private String password;

    void setpassword(String code){
        this.password = code;
    }


    void setName(String n){
        this.name = n;
    }

    public String getName(){
        return name;
    }
}

class Encapsulation_task3{
    public static void main(String[] args) {
        
        user user1 = new user();
        user1.setpassword("Abhi");
        user1.setName("Patil");

        System.out.println(user1.getName());
        


    }
}