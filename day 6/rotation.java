import java.util.Scanner;
public class demo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string s1:");
        String s1 = sc.nextLine();
        System.out.println("Enter a string s2:");
        String s2 = sc.nextLine();
        if(s1.length() == s2.length() && (s1+s1).contains(s2)) {
            System.out.println("s2 is a rotation of s1");
        } else {
            System.out.println("s2 is not a rotation of s1");
            return;
        }
       
       
    }
}