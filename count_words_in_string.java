class count_words_in_string{
    public static void main(String[] args){
        
        String s = "abhishek patil is learning java";
        int count = 1;

        for(int i=0; i<s.length(); i++){

            if(s.charAt(i) == ' '){
                count++;
            }
     }
    System.out.println("Words = " + count);

  }
}
