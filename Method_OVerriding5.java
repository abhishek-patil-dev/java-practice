class Payment{
    public void Pay(double amount){
        System.out.println("Processing Payment:");
    }
}
class UPI extends Payment{
    public void Pay(double amount){
        System.out.println("Paid Using UPI: " + amount);
    }
}
class CreditCard extends Payment{
    public void Pay(double amount){
        System.out.println("Paid Using CreditCard: " + amount);
    }
}

class Method_OVerriding5{
    public static void main(String[] args){

        UPI u = new UPI();
        u.Pay(5000);
        CreditCard c = new CreditCard();
        c.Pay(10000);
    }
}
