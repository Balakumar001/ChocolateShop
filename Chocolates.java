import java.util.Scanner;

class Chocolate {

    int id;
    String name;
    int quantity;
    double price;

    Chocolate(int id,
               String name,
               int quantity,
               double price) {

        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
}

class ShopController {

    Chocolate[] chocolates;

    int count;

    ShopController(int size) {

        chocolates =
                new Chocolate[size];

        count = 0;
    }

    void addChocolate(
            int id,
            String name,
            int quantity,
            double price) {

        chocolates[count++] =
                new Chocolate(
                        id,
                        name,
                        quantity,
                        price
                );
    }

    Chocolate[] getChocolates() {

        return chocolates;
    }

    int getCount() {

        return count;
    }

    Chocolate searchChocolate(
            String name) {

        for (int i = 0;
             i < count;
             i++) {

            if (chocolates[i]
                    .name
                    .equalsIgnoreCase(name)) {

                return chocolates[i];
            }
        }

        return null;
    }

    String buyChocolate(
            String name,
            int qty) {

        Chocolate c =
                searchChocolate(name);

        if (c == null) {

            return "Chocolate Not Found";
        }

        if (c.quantity >= qty) {

            c.quantity -= qty;

            return "Purchase Successful";
        }

        return "Not Enough Stock";
    }
}

class ShopView {

    Scanner sc =
            new Scanner(System.in);

    void showMenu() {

        System.out.println(
                "\n--- Chocolate Shop Menu ---"
        );

        System.out.println(
                "1. Display Chocolates"
        );

        System.out.println(
                "2. Search Chocolate"
        );

        System.out.println(
                "3. Buy Chocolate"
        );

        System.out.println(
                "4. Exit"
        );
    }

    int getChoice() {

        System.out.print(
                "Enter choice: "
        );

        return sc.nextInt();
    }

    String getName(String msg) {

        sc.nextLine();

        System.out.print(msg);

        return sc.nextLine();
    }

    int getQuantity(String msg) {

        System.out.print(msg);

        return sc.nextInt();
    }

    void displayChocolates(
            Chocolate[] chocolates,
            int count) {

        System.out.println(
                "\nAvailable Chocolates:"
        );

        for (int i = 0;
             i < count;
             i++) {

            System.out.println(

                    chocolates[i].id +

                    " - " +

                    chocolates[i].name +

                    " - Qty: " +

                    chocolates[i].quantity +

                    " - Price: " +

                    chocolates[i].price
            );
        }
    }

    void showMessage(String msg) {

        System.out.println(msg);
    }
}

public class Chocolates {

    public static void main(
            String[] args) {

        ShopController controller =
                new ShopController(10);

        ShopView view =
                new ShopView();

        controller.addChocolate(
                1,
                "Dairy Milk",
                20,
                50
        );

        controller.addChocolate(
                2,
                "KitKat",
                15,
                20
        );

        controller.addChocolate(
                3,
                "Snickers",
                10,
                40
        );

        while (true) {

            view.showMenu();

            int choice =
                    view.getChoice();

            switch (choice) {

                case 1:

                    view.displayChocolates(

                            controller
                                    .getChocolates(),

                            controller
                                    .getCount()
                    );

                    break;

                case 2:

                    String search =

                            view.getName(
                                    "Enter chocolate name: "
                            );

                    if (controller
                            .searchChocolate(search)
                            != null) {

                        view.showMessage(
                                "Chocolate Found"
                        );
                    }

                    else {

                        view.showMessage(
                                "Chocolate Not Found"
                        );
                    }

                    break;

                case 3:

                    String buy =

                            view.getName(
                                    "Enter chocolate name: "
                            );

                    int qty =

                            view.getQuantity(
                                    "Enter quantity: "
                            );

                    view.showMessage(

                            controller
                                    .buyChocolate(
                                            buy,
                                            qty
                                    )
                    );

                    break;

                case 4:

                    System.out.println(
                            "Exiting..."
                    );

                    return;

                default:

                    System.out.println(
                            "Invalid Choice"
                    );
            }
        }
    }
}