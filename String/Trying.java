 class Trying{
    public static void main(String[] args){
        String s = new String("hello");// by usihg new keywords
        System.out.println(s.length());

        String a =" hii";// by using string literal

        System.out.println(s.concat(a));

        System.out.println(a.toUpperCase());
        System.out.println(a.toLowerCase());

        System.out.println(s.trim());// removes only the character from beginning an end
          
          System.out.println("k hunxa herum hai ta muji");
        System.out.println(s.isEmpty());
        System.out.println(s.startsWith("h"));

        System.out.println(s.endsWith("s"));

        System.out.println(s.contains("ell"));
        System.out.println(s.charAt(0));

        System.out.println(s.replace("h","k"));

        System.out.println(s.substring(1,4));// it also extract 
          System.out.println("hya bata suru");
        char[] s2 = new char[5];
        s.getChars(1,4,s2,0);
        System.out.println(s2);

        char str[]= s.toCharArray();
        System.out.println(str[3]);

        for(int i=0;i<str.length;i++){
            System.out.println(str[i]);
        }
      
      char[] k = "java programming".toCharArray();
       
      System.out.println(k.length);


    }
 }