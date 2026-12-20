
class enhanced_loop{
    public static void main(String[] args){

        int arr[][] = {{3543,546,6,5,56,7,65} , {2,3432,45,435,3523},{3,5345,345,45,3534,5,3}};
        int counteven=0 , countodd=0;

        for(int row[] : arr){
            for(int n : row){
            if(n % 2 == 0){
                System.out.println("even num: " + n);
              
            }
        
            else{
                System.out.println("Odd num: " + n);    
            }
            }
           //System.out.println(n);
        }
    }
}