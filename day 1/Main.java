public class Main{
    void display(){
        int i =0;
        System.out.println(++i);
    }
    static int c =0;
    static void disp(){
        System.out.println(++c);
    }
    public static void main(String[] args){
        Main m = new Main();
        m.display();
        m.disp();
        disp();
    }
}