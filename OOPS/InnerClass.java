package OOPS;
class Basic {
    class Basic2 {
        String s = "Hello";
    }
}
public class InnerClass {
    public static void main(String[] args) {
        Basic b = new Basic();
        
        Basic.Basic2 b1 = b.new Basic2();
        System.out.println(b1.s);
    }
}
