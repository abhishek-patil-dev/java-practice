class Login{
    private String Username;
    private String Password;

    public void setPass(String pass){
        if(pass.length() >= 6){
        this.Password = pass;
        }
    }

    public void setUname(String name){
        if(!name.isEmpty()){
            this.Username = name;
        }
        else{
            System.out.println("Invalid Name");
        }
    }

    public String getUname(){
        return Username;
    }
}

class Encapsulation_task6{
    public static void main(String[] args){
        Login l1 = new Login();
        l1.setPass("Abhi@");
        l1.setUname("");
        l1.setPass("Msdhoni@777");
        l1.setUname("Patil");

        System.out.println("User Name : " + l1.getUname());
    }
}