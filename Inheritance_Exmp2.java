

class Inheritance_Exmp2{
    public static void main(String[] args) {
        
        VeryAdvCalc obj = new VeryAdvCalc();
        int r1 = obj.add(10 , 20);
        int r2 = obj.sub(20 , 10);
        int r3 = obj.multi(20 , 10);
        double r4 = obj.div(40 , 20);
        double r5 = obj.power(2 , 4);

       // System.out.println(" Sum = " + r1 + " Sub = " + r2 + "  multi = " + r3 + "  div = " + r4 + " Power = " + r5);
          System.out.println("Sum = " + r1);
          System.out.println("Sub = " + r2);
          System.out.println("multi = " + r3);
          System.out.println("Div = " + r4);
          System.out.println(" power = " + r5);
   
    }

}