import java.util.Scanner; // While not needed for this class, it was in the original block

public class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double CalculateArea() {
        return length * width;
    }

    public double GetLength() {
        return length;
    }

    public double GetWidth() {
        return width;
    }
}