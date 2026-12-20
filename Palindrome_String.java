class Palindrome_String{
    public static void main(String[] args) {
        
       // String s = "Abhi";
        String s = "madam";
        String rev = "";

        for(int i=s.length()-1; i>=0; i--){
            rev = rev + s.charAt(i);
        }

        if(s.equals(rev)){
            System.out.println(s + " String is Palindrome");
        }
        else{
            System.out.println(s + " String is Not Palindrome");
        }
    }
}