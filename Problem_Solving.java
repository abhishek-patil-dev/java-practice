// class Problem_Solving{
//     public static void main(String[] args){

//         String n = "Abhishek";
//         int count = 0;
//         int consonants = 0;

//         for(int i=0; i<n.length(); i++){

//           char   s = n.charAt(i);

//           if(s == 'a' || s == 'i' || s == 'e' || s == 'o' || s == 'u' || s == 'A' || s == 'E' || s == 'I' || s == 'O' || s == 'U'){

//             count++;
//           }
//           else if(s != ' '){

//             consonants++;

//           }

//         }
        
//         System.out.println("Vowels : " + count);
//         System.out.println("Consonants : " + consonants);
    
// }
//     }


class Problem_Solving{
    public static void main(String[] args) {
    

    String s = "java";
    String rev = "";

    for(int i= s.length() - 1; i>=0; i--){
       rev = rev + rev.charAt(i);
    }
    System.out.println("Original String : " + s);
    System.out.println("Revers String : " + rev); 
}
}