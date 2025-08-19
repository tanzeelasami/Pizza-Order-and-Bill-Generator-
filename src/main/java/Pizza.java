
import org.w3c.dom.ls.LSOutput;

public class Pizza {
    String name;
    int cheezy_Pizza = 300;
    int quantity;
    boolean cheez = false;
    boolean toopings = false;

    Pizza(String name, int quantity, boolean cheez, boolean toopings) {
        this.name = name;
        this.quantity = quantity;
        this.cheez = cheez;
        this.toopings = toopings;
    }

    public void billPay(int quantity) {
        int total = cheezy_Pizza * quantity;

        if (cheez) {
            total += quantity * 100;
            System.out.println(" only cheez is added :" + total);
        }
        if (toopings) {
            total += quantity * 60;
            System.out.println("only toopings is added " + total);

        } else {
            System.out.println(" only base pizza is ready :");
        }

        System.out.println("Base Pizza (" + name + ") x " + quantity + " = " + (total * quantity));
        System.out.println("Total Bill: " + total);
    }
}



