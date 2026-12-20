class BankAccount{
    private int balance;

    public void setBalance(int amount){
        if(amount > 0){
            this.balance = amount;
        }else{
            System.out.println("Invalid Balance");
        }
    }

    public int getBalance(){
        return balance;
    }
}

class Encapsulation_task7{
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();
        b1.setBalance(-1);
        b1.setBalance(5000);
        
        System.out.println("Balance: " + b1.getBalance());

    }
}