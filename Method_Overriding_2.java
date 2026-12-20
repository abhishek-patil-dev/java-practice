

class Shape{

    public double area(){
        return 0;
    }
}
class Rectangle extends Shape{
    double length;
    double breadth;

    public Rectangle(double length , double breadth){
        this.length = length;
        this.breadth = breadth;
    }

    public double area(){
        return length * breadth;
    }
}
class Circle extends Shape{
    double radius;

    public Circle(double rad){

        this.radius = rad;
    }

    public double area(){
        return 3.14 * radius * radius;
    }
}

class Method_Overriding_2{
    public static void main(String[] args){

        //  double r = new Shape().area(6);//ananymous object
        //  System.out.println(r);

        Shape s1 = new Circle(7);//Runtime Polymorphism
        Shape s2 = new Rectangle(10 , 5);
        System.out.println("Rectangle area: " + s2.area());
        System.out.println("Circle area: " + s1.area());
    }
}