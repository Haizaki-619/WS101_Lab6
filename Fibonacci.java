import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int N = scan.nextInt();
        scan.close();

        int a = 0;
        int b = 1;
        int c = a + b;

        IO.println("Fibonacci Series: ");

        for (int i = 0; i < N; i++) {
            System.out.print(a + " ");

            a = b;
            b = c;
        }
        IO.println();
    }
}
