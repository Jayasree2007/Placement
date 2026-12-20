public class Main{
    int x;
    void value(int y){
        x=y;
        System.out.println(x);
    }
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
        Main m1 = new Main();
        m.display();
        m.value(23);
        m1.value(30);
        disp();
    }