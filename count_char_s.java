class count_char_s{
    public static void main(String[] args){

        String s = "abhishek patil";

        int count = 0;

        for(int i=0; i<s.length(); i++){
            if('a' == s.charAt(i)){
                count++;
            }
        }
        System.out.println(" a = " + count);

    }
}