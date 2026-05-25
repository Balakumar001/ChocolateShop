import java.util.Scanner;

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