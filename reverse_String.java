class reverse_String{
    public static void main(String[] args){

        String s = "Abhishek Taur";

        // for(int i=s.length() - 1; i>=0; i--){
        //     System.out.print(s.charAt(i));
        // }

        String rev = "";

        for(int i=s.length() - 1; i>=0; i--){
            rev = rev + s.charAt(i);
        }

        System.out.println("Original String: " + s);
        System.out.println("Reversed String: " + rev);
    }
}