import java.util.Scanner;

class Pizza {

    int price;
    boolean extraCheese;
    boolean extraToppings;
    boolean isDelux;

    Pizza(int price, boolean isDelux) {
        this.price = price;
        this.isDelux = isDelux;
    }

    void addExtraCheese() {
        if (!isDelux) {
            extraCheese = true;
            price += 100;
        }
    }

    void addExtraToppings() {
        if (!isDelux) {
            extraToppings = true;
            price += 150;
        }
    }

    void generateBill(String pizzaType) {
        System.out.println("\n------ PIZZA BILL ------");
        System.out.println("Pizza Type : " + pizzaType);

        if (extraCheese) {
            System.out.println("Extra Cheese : ₹100");
        }
        if (extraToppings) {
            System.out.println("Extra Toppings : ₹150");
        }

        System.out.println("Total Amount : ₹" + price);
        System.out.println("------------------------");
    }
}

public class PizzaBillGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Pizza pizza = null;
        String pizzaType = "";

        System.out.println("🍕 Welcome to Pizzamania 🍕");
        System.out.println("1. Veg Pizza");
        System.out.println("2. Non-Veg Pizza");
        System.out.println("3. Delux Veg Pizza");
        System.out.println("4. Delux Non-Veg Pizza");
        System.out.print("Select Pizza Type: ");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                pizza = new Pizza(300, false);
                pizzaType = "Veg Pizza";
                break;

            case 2:
                pizza = new Pizza(400, false);
                pizzaType = "Non-Veg Pizza";
                break;

            case 3:
                pizza = new Pizza(550, true);
                pizzaType = "Delux Veg Pizza";
                break;

            case 4:
                pizza = new Pizza(650, true);
                pizzaType = "Delux Non-Veg Pizza";
                break;

            default:
                System.out.println("Invalid Choice!");
                sc.close();
                return;
        }

        if (!pizza.isDelux) {
            System.out.print("Add Extra Cheese (yes/no): ");
            if (sc.next().equalsIgnoreCase("yes")) {
                pizza.addExtraCheese();
            }

            System.out.print("Add Extra Toppings (yes/no): ");
            if (sc.next().equalsIgnoreCase("yes")) {
                pizza.addExtraToppings();
            }
        }

        pizza.generateBill(pizzaType);
        sc.close();
    }
}
