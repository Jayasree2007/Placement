

import java.util.Scanner;
import java.util.regex.*;
public class demo {
    public static void main(String[] args) {
    	//String mobile ="6384035752";
        //System.out.println(mobile.matches("[6-9][0-9]{9}"));
    	Scanner sc = new Scanner(System.in);
    	String s = sc.nextLine();
    	if(s.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
    		System.out.println("true");
    	}
    	else {
    		System.out.println("false");
    	}	
    	    
    }
}
//Validate an email address.