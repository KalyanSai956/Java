package OOPS;


interface Fun1 {
    int a = 10; //variables must be declared and assign value
    void display();  //methods in interface don't have body
}

interface Fun2 {
    int b = 78;
}

class Fun3 implements Fun1,Fun2 {
    @Override
    public void display() {
        System.out.println("Hello");
    }
}
public class Interface {
    public static void main(String[] args) {
        Fun3 f = new Fun3();
        f.display();
    }
}
