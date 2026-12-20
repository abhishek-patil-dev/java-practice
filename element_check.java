class element_check{
    public static void main(String[] args) {
          int arr[] = { 12,343,34,54,56,67,6543,2,32,212,112,21,34,35,4,656,7};

          int target = 67;
          boolean found = false;

          for(int i=0; i<arr.length; i++){
            if(arr[i] == target){
                found = true;
                break;
            }
          }
            if(found){
                System.out.println(target + " :is exist in array");
            }
            else{
                System.out.println(target + "is does not exist in array");
            }
          
    }
}