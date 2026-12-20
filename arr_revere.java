class arr_reverse{
    public static void main(String[] args) {
        int arr[] = {22, 22, 33, 33, 44, 44, 55, 55, 66};
        

       for(int i=0; i<arr.length; i++){
        for(int j=i; j<arr.length; j++){

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
       
       System.out.print(arr[i] + "  ");
       }
    }
}