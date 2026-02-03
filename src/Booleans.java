public class Booleans {
    public static void main(String[] args) {
        int milkAmount = 700; // ml
        int powderAmount = 900; // g
        int eggsCount = 3; // items
        int sugarAmount = 90; // g
        int oilAmount = 30; // ml
        int appleCount = 8; // items

        // Example
        // apples - 5
        if (appleCount >= 5) {
            System.out.println("Apple juice");
        }

        // powder - 400 g, sugar - 10 g, milk - 1 l, oil - 30 ml
        if (powderAmount >= 400 && sugarAmount >= 10 && milkAmount >= 1 && oilAmount >= 30) {
            System.out.println("Pancakes");
        }

        // milk - 300 ml, powder - 5 g, eggs - 5
        if (milkAmount >= 300 && powderAmount >= 5 && eggsCount >= 5) {
            System.out.println("Omelette");
        }

        if (milkAmount >= 100 && powderAmount >= 300 && eggsCount >= 5 && appleCount >= 3) {
            System.out.println("Apple pie");
        }

    }

}
