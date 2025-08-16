package OOPS;

class Basic {
    public void fun() {
        System.out.println(1);
    }
}

class Basic2 extends Basic {
    //Child fun() overrides Parent fun() so -> output :2
    @Override
    public void fun() {
        System.out.println(2);
    }
}
public class OverRide {
    public static void main(String[] args) {
        Basic2 b = new Basic2();
        b.fun();
    }
}
