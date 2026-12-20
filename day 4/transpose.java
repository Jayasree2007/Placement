
import java.util.Scanner;

public class demo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size n1 :");
        int n1 =sc.nextInt();
        System.out.println("enter array size n2 :");
        int n2 =sc.nextInt();
        
        int[][] arr  = new int[n1][n2];
        System.out.println("enter array :");
        for(int i =0; i<n1;i++) {
        	for(int j =0; j<n2;j++) {
        		arr[i][j] = sc.nextInt();	
        	}	
        }
        
        for(int j =0; j<n2;j++) {
        	for(int i =0; i<n1;i++) {
        		System.out.print(arr[i][j]+" ");
                System.out.println();
        	}	
        }
       
         
    } 
}