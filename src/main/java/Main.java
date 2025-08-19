
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Pizza House!");
        boolean moreOrders = true;

        while (moreOrders) {
            System.out.println("\nChoose your Pizza:");
            System.out.println("1. Capsicum (300)");
            System.out.println("2. Margherita (200)");
            System.out.println("3. Mushroom (250)");
            System.out.println("4. Onion (200)");
            int choice = sc.nextInt();

            String name = "";
            int price = 0;

            switch (choice) {
                case 1:
                    name = "Capsicum";
                    price = 300;
                    break;
                case 2:
                    name = "Margherita";
                    price = 200;
                    break;
                case 3:
                    name = "Mushroom";
                    price = 250;
                    break;
                case 4:
                    name = "Onion";
                    price = 200;
                    break;
                default:
                    System.out.println("Invalid choice!");
                    continue;
            }

            System.out.println("Enter quantity: ");
            int qty = sc.nextInt();

            System.out.println("Do you want extra cheese? (yes/no): ");
            String cheeseAns = sc.next();
            boolean cheese = cheeseAns.equalsIgnoreCase("yes");

            System.out.println("Do you want extra toppings? (yes/no): ");
            String toppingAns = sc.next();
            boolean toppings = toppingAns.equalsIgnoreCase("yes");

            // Yahan Pizza object banao
            Pizza p = new Pizza(name, qty, cheese, toppings);

            // Bill print karo
            p.billPay(qty);

            System.out.println("\nDo you want more orders? (yes/no): ");
            String more = sc.next();
            moreOrders = more.equalsIgnoreCase("yes");
        }


        System.out.println("Thanks for visiting Pizza House!");
    }
}




