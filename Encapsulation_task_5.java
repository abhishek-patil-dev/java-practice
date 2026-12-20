class Product{
    private int price;
    private String productname;

    public void setPrice(int p){
        if(p > 0){
        this.price = p;
        }else{
            System.out.println("Invalid Price");
        }
    }

    public void setPname(String n){
        this.productname = n;
       
    }

    public int getPrice(){
        return price;
    }

    public String getPname(){
        return productname;
    }


}


class Encapsulation_task_5{
    public static void main(String[] args){

        Product p1 = new Product();
        p1.setPname("Laptop");
        p1.setPrice(-50000);
        p1.setPrice(50000);

        System.out.println("Product Name : " + p1.getPname());
        System.out.println("Product Price : " + p1.getPrice());

    }
}