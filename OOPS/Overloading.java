package OOPS;


class Over {
    public void fun() {
        System.out.println(1);
    }
    public void fun(int a) {
        System.out.println(2);
    }
    public void fun(int a,int b) {
        System.out.println(3);
    }
    public void fun(int a,String b) {
        System.out.println(4);
    }
    public void fun(String b,int a) {
        System.out.println(5);
    }
}
public class Overloading {
    public static void main(String[] args) {
        Over o = new Over();
        o.fun();
        o.fun(1);
        o.fun(1,2);
        o.fun(1,"Sai");
        o.fun("Kalyan",8);
    }
}
