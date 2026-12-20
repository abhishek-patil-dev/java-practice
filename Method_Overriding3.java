class Bank{

    public double getInterestRate(){
        return 5.0;
    }
}
class SBI extends Bank{
    public double getInterestRate(){
        return 6.5;
    }
}

class HDFC extends Bank{
    public double getInteresRate(){
        return 7;
    }
}

class Method_Overriding3{
    public static void main(String[] args) {
        
        Bank b1 = new SBI();
        Bank b2 = new HDFC();
        System.out.println( " Interest Rate OF SBI: " + b1.getInterestRate());
        System.out.println(" Interest Rate of HDFC: " + b2.getInterestRate());
    }
}