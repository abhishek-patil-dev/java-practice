class String_Vowels{
    public static void main(String[] args) {

     String s = "abhishek patil";
     int countvowels =0;
     int countcon =0;

     for(int i=0; i<s.length(); i++){
        char ch = s.charAt(i);
        if(ch == 'a' || ch == 'e' ||ch=='i' ||ch=='o' ||ch=='u' ){
           
            countvowels++;
        }
        else if(ch != ' '){

            countcon++;
        }
    
     }   
      System.out.println("vowels = " + countvowels);
      System.out.println("consonants = " + countcon);

    }
}