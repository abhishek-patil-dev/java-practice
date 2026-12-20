 class Order{
    public void deliveryTime(){
        System.out.println("Standard Delivery Time:");
    }
 }
 class ExpressOrder extends Order{
    public void deliveryTime(){
        System.out.println("Delivery in 1 day");
    }
 }
 class NormalOrder extends Order{
    public void deliveryTime(){
        System.out.println("Delivery in 5 days:");
    }
 }

 class Method_Overriding7{
    public static void main(String[] args) {
        
        ExpressOrder O = new ExpressOrder();
        NormalOrder N = new NormalOrder();
        
        O.deliveryTime();
        N.deliveryTime();
    }
 }