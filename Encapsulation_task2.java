class BankAccount{
    private int balance;

    public void setbalance(int amount){
        if(amount >= 1000){
            this.balance = amount;
        }
        else{
             System.out.println("balance shouuld be 1000");
        }
    }

    public int getbalance(){
        return balance;
    }
}

class Encapsulation_task2{
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();
        b1.setbalance(5000);
        b1.setbalance(500);

        System.out.println(b1.getbalance());
        
    }
}