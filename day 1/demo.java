
public class Main{
    
    static{
        System.out.println("static block");
        
    }
    static void display(){
        System.out.println("static func");
    }
    Main(){
        System.out.println("constructor");
    }
    static int i =5;
    
	public static void main(String[] args) {
	   Main m = new Main();
	   System.out.println(i);

	}
}










