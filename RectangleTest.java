import java.util.Scanner;

// Note: If you compile this file, you must ensure Rectangle.class is available.
public class RectangleTest {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter length of the rectangle: ");
        double length = scan.nextDouble();

        System.out.print("Enter width of the rectangle: ");
        double width = scan.nextDouble();

        scan.close();

        Rectangle rect = new Rectangle(length, width);

        IO.println("Length: " + rect.GetLength());
        IO.println("Width: " + rect.GetWidth());
        IO.println("Area: " + rect.CalculateArea());
    }
}