import java.util.ArrayList;
import java.util.Scanner;

public class Products {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 45.50));
        products.add(new Product("Mouse", 14.99));
        products.add(new Product("Keyboard", 70.00));
        products.add(new Product("Monitor", 140.00));
        products.add(new Product("Charger", 10.20));
        products.add(new Product("Headphones", 80.00));

        IO.print("Enter minimum price: ");
        double minPrice = scan.nextDouble();
        scan.close();

        long count = products.stream()
                .filter(product -> product.getPrice() > minPrice)
                .count();

        IO.println("\nExpensive Products:");
        products.stream()
                .filter(product -> product.getPrice() > minPrice)
                .forEach(product -> IO.println(product.getName() + ": $" + product.getPrice()));

        IO.println("\nTotal found: " + count);
    }
}