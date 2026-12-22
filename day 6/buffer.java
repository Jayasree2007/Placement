import java.util.Scanner;

public class demo {

    public static void main(String[] args) {
         StringBuilder s = new StringBuilder("java");
         System.out.println(s.append("program"));
         System.out.println(s.insert(4," "));
         System.out.println(s.replace(5, 11,"PROGRAM"));
         System.out.println(s.reverse());
         System.out.println(s.delete(5, 11));
         System.out.println(s.deleteCharAt(2));
         s.setCharAt(5, 'x');
         System.out.println(s);
         System.out.println(s.charAt(0));
         System.out.println(s.indexOf("v")); 
         System.out.println(s.lastIndexOf("a"));
         System.out.println(s.substring(1,3));
         
   
       
    }
}
