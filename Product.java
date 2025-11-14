public class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class IO {

    public static void println(Object message) {
        System.out.println(message);
    }

    public static void println() {
        System.out.println();
    }

    public static void print(Object message) {
        System.out.print(message);
    }
}