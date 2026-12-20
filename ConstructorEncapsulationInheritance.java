
class BankAccount{
    private String accountNumber;
    private double balance;

    BankAccount(String Ac , double Bal){
    this.accountNumber = Ac;
    this.balance = Bal;
}

public void Deposite(double amount){
    if(amount>0){
        balance = balance + amount;
    }
}

public void withdraw(double amount){
    if(amount > 0 && balance >= amount){
        balance = balance - amount;
    }
    else{
        System.out.println("Insufficient Balance");
    }
}
public double getBalance(){
    return balance;
}
}
class SavingAccount extends BankAccount{
    private double interestRate;

    public SavingAccount(String Ac, double Bal , double rate) {
        super(Ac , Bal);// calls parent constructor
        /*If parent has only parameterized constructor,
then child must call super() with arguments.*/
        this.interestRate = rate;
    }

   public  double calculateInterest(){
    return getBalance() * interestRate / 100;
    }
}


class ConstructorEncapsulationInheritance{
    public static void main(String[] args) {

        SavingAccount obj = new SavingAccount("accc484rf" , 10000 , 5);
        obj.Deposite(2000);
        obj.withdraw(3000);
        
        System.out.println("Interest: " + obj.calculateInterest());
        System.out.println("Final Balance: " + obj.getBalance());

        
    }
}