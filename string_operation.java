class string_operation{
    public static void main(String[] args) {
        
    //     String name = new String("Abhi");
    //     name = " Patil " + name;

    //     String s1 = "Abhishek taur";
    //     String s2 = "AbhishEk taur";
    //     String s3 = "MS Dhoni";
    //     String s4 ="";

        
    //     //char ch = name.charAt(7);
    //     System.out.println(name.charAt(4));

    //     System.out.println(name.length());

    //     System.out.println(s1.equals(s2));

    //     System.out.println(s1.equalsIgnoreCase(s2));

    //     System.out.println(s1.toUpperCase());

    //     System.out.println(s3.toLowerCase());

    //     System.out.println(s1.substring(0,6));

    //     boolean na = s3.contains("dhoni");
    //     System.out.println(na);
        
    //    //System.out.println(s1.startsWith("Ab"));

    //    System.out.println(s2.endsWith("ur"));

    //    System.out.println(s1.indexOf("h"));

    //    System.out.println(s1.replace("shek" , "jeet"));

    //    System.out.println(s4.isEmpty());

    StringBuffer sb = new StringBuffer("Abhi");
    sb.append(" Taur Patil");
   // System.out.println(sb);
   //sb.reverse();

     sb.setLength(30);
    System.out.println(sb);
    System.out.println(sb.capacity());

    // System.out.println(sb.insert(5,"dada "));
    // System.out.println(sb.deleteCharAt(5));
    System.out.println();

    StringBuilder s = new StringBuilder("patil");
    s.append(" Abhi ");


    //s.deleteCharAt(3);
   // s.reverse();
    System.out.println(s);
    System.out.println(s.capacity());





    }
}