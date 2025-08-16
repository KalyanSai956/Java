package OOPS;


class Chai {
    private String branch;
    int cups;
    int pricepercup;
    int customers;

    public Chai(String branch,int cups,int pricepercup,int customers) {
        this.branch = branch;
        this.cups = cups;
        this.pricepercup = pricepercup;
        this.customers = customers;
    }
    public void AnnaChai() {
        cups = cups + customers;
    }
    public void revenue() {
        System.out.println("Revenue: "+cups*pricepercup);
    }
    public void display() {
        System.out.println(branch);
        System.out.println(cups);
        System.out.println(pricepercup);
        revenue();
    }

}

public class BasicOops {
    public static void main(String[] args) {
        Chai c = new Chai("My",0,10,6);
        System.out.println(c.cups);
        c.AnnaChai();
        c.display();
    }
}
