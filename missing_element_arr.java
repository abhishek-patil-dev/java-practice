class missing_element_arr{
    public static void main(String[] args) {
        
        int a[] = {1,3,5,4};
        int n = 5;

        int cal = n*(n+1)/2;
        int real = 0;

        for (int i= 0; i<a.length; i++) {
            real = real + a[i];
            
        }
        System.out.print("Missing element: " + (cal - real));
    }
}