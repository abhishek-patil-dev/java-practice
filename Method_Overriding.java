class Shape{

    public void area(){
        System.out.println("Calculating area");
    }
}
class Circle extends Shape{
    public void area(){
        System.out.println("3.14 * r * r");
    }
}

class Method_Overriding{
    public static void main(String[] args) {
        Shape obj = new Circle();// This is called Runtime Polymorphism
        obj.area();
        
    }
}