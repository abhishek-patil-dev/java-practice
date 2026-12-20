class remove_dublicate{
    public static void main(String[] args){

        int arr[] = {22, 22, 33, 33, 44, 44, 55, 55, 66};

        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i] == arr[j]){
                    System.out.println("Duplicate Numbers: " + arr[i]);
                }
            }
        }
        // int j=0;
        // for(int i=0; i<arr.length; i++){
        //     if(arr[i] != arr[j]){
        //         j++;

        //         int temp = arr[i];
        //         arr[i] = arr[j];
        //         arr[j] = temp;
        //     }
        // }
        // System.out.println("Duplicate Numbers: ");
        // for(int i=0; i<j; i++){
        //     System.out.print("  "+arr[i] + " ");
        // }



        
    }
}

