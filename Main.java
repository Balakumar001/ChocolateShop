public class Main {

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