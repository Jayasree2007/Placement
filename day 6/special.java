import java.util.Scanner;
import java.util.regex.*;
public class demo {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	String s = sc.nextLine();
    	int count =0;
    	
    	for(int i=0; i<s.length();i++) {
    		String ch = String.valueOf(s.charAt(i));
    		//("[^a-zA-Z0-9\\s]") ^ means not
    		//if(!ch.matches("[0-9]+") && !ch.matches("[a-zA-Z]"))
    			if(ch.matches("[^a-zA-Z0-9\\s]")) {
        			count++;
        		}	
    		
    	}
        System.out.println(count);
    	    
    }
}