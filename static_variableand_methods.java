class Mobile1{
    String brand;
    int price;
    static String name1;

    public void show(){

        System.out.println(brand + ": " + price + ": " + name1);
    }

    static void print(){
        System.out.println(name1);
    }

    static void  show1(Mobile1 obj1){
        
        System.out.println(obj1.brand + ": " + obj1.price + ": " + name1);

    }

   
    static{
      name1 = "Abhi Patil"; /* eth apn static variable la value assign keliy class laod hotch static block exucute
      hoto ani akdch print hoto pn apn prt main method mdhe value reassign kliy mnun ti print hotey
      */
    System.out.println(name1);
    }
}

class static_variableand_methods{
        public static void main(String[] args){

        Mobile1 obj1 = new Mobile1();
        obj1.brand = "Samsung";
        obj1.price = 120000;
        
        //obj1.name1 = "Abhi"; // there is no need to print name because static variable is 
        //set by default value what  user set


        Mobile1 obj2 = new Mobile1();
        obj2.brand = "Apple";
        obj2.price = 100000;
        

       Mobile1.name1 = "Smartphone";//reassigning of value to static variable

        obj1.show();
        obj2.show();
        obj1.show1(obj1);
        obj1.print();


    }
}