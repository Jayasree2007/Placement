import java.util.Scanner;

public class demo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size n1 :");
        int n1 =sc.nextInt();
        System.out.println("enter array size n2 :");
        int n2 =sc.nextInt();
        
        int[][] arr1 = new int[n1][n2];
        System.out.println("enter 1st array :");
        for(int i =0; i<n1;i++) {
        	for(int j =0; j<n2;j++) {
        		arr1[i][j] = sc.nextInt();	
        	}	
        }
        int[][] arr2 = new int[n1][n2];
        System.out.println("enter 2nd  array :");
        for(int i =0; i<n1;i++) {
        	for(int j =0; j<n2;j++) {
        		arr2[i][j] = sc.nextInt();	
        	}	
        }
       
        for(int i =0; i<n1;i++) {
        	for(int j=0;j<n2;j++) {
        		int result =arr1[i][j]+arr2[i][j];
        		
        		System.out.print(result+" ");
        		
        		
        	}
        	System.out.println();
        }   
    } 
}