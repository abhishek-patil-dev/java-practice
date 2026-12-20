class Mobile{
    private String ownerName;
    private String password;
    private int batteryPercentage;


    public void setOwenerName(String name){
        this.ownerName = name;
    }

    public String getOwnerName(){
        return ownerName;
    }

    public void setPassword(String pass){
        if(pass.length()>=4 && pass.length() <= 8){
            this.password = pass;
        }
        else{
            System.out.println("Invalid Password");
        }
    }

    public void setBattery(int battery){
        if(battery >= 0 && battery <= 100){
            this.batteryPercentage = battery;
        }
        else {
            System.out.println("Invalid Battery Percentage");
        }
    }

        public void chargeBattery(int amount){
            if(amount > 0 ){
                batteryPercentage = batteryPercentage + amount;

                if(batteryPercentage > 100){
                    batteryPercentage = 100;
                }
            }
        }

        public void usePhone(int amount ){
            if(amount > 0 ){
                if(amount <= batteryPercentage)
                batteryPercentage = batteryPercentage - amount;
            }
            else{
                System.out.println("Battery is too low");
            }
        }

        public int getBattery(){
            return batteryPercentage;
        }
    }



class practice1{
    public static void main(String[] args) {
        
        Mobile M1 = new Mobile();

        M1.setOwenerName("Abhishek");
        M1.setPassword("a234sfgh");
        M1.setBattery(40);
        M1.chargeBattery(54);
        M1.usePhone(30);
       
       System.out.println("Owner : " + M1.getOwnerName() + "%");
       System.out.println("Battery : " + M1.getBattery() + "%");
        
    }
}