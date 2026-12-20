package practice_java;

import java.util.Scanner;

public class demo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        System.out.println("Enter target:");
        int target = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {

            arr[i] = sc.nextInt();

            if(arr[i] == target) {

                System.out.println(i + " " + (i+1));
                return;
            }
        }
       
    }
}