class ATM{
    private String accountHolder;
    private int pin;
    private int balance;

    public void setPin(int pin){
        if(pin >= 1000 && pin <= 9999){
          this.pin = pin;
        }
        else{
            System.out.println("Invalid pin");
        }
    }

    public void deposite(int deposite){
        if(deposite > 0){
            balance+=deposite;
        }
        else {
            System.out.println("Invalid amount");
        }
    }

    public void withDraw(int amount){
        if(balance >= amount){
            balance = balance - amount;
            System.out.println("New Balance "  + balance);
        }
        else{
            System.out.println("Insufficient fund");
        }
    }

    public int getBalance(){
        return balance;
    }
}

class practice{
    public static void main(String[] args) {

        ATM a = new ATM();
        a.deposite(2000);
        a.withDraw(3000);
        a.setPin(1234);

        System.out.println( "balance : " + a.getBalance() );
        
    }
}