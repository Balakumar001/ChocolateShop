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