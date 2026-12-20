class A{
   
   public A(){
    super();
    System.out.println("Default Constructor in A class" );
   }

   public A(int n){
    super();
    System.out.println("Paramiterized Constructor in A class");
   }
}

class B extends A{

    public B(){
        super();
        System.out.println("Default Constructor in B class");
    }

    public B(int n){
        super();
        System.out.println("Paramiterized Constructor in B Class");
    }
}

class inheritance_exp1{
    public static void main(String[] args) {
        
        B obj = new B(9);

    }
}