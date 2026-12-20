import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        float  f= sc.nextFloat();
        String s = sc.next();
        String s1 = sc.nextLine();
        
        
        System.out.printf("%d\n%.3f",i,f);
        System.out.println(s+"\n"+s1);
        
        
    }
}