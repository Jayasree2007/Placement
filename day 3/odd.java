import java.util.Scanner;

public class demo {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int[] arr = new int[n];
       int evensum = 0;
       int oddsum = 0;
       
       for(int i =0; i<n;i++) {
    	   arr[i] = sc.nextInt();
    	   if(arr[i] % 2==0) {
    		   evensum =evensum+arr[i];
    	   }
    	   else {
    		   oddsum = oddsum+arr[i];
    	   }
    	   
       }
       System.out.println("evensum: "+evensum);
 	   System.out.println("oddsum: "+oddsum);   
    }
}