import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a word or phrase: ");
        String input = scan.nextLine();
        scan.close();

        String cleaned = input.replace(" ", "").toLowerCase();
        String reversed = new StringBuilder(cleaned).reverse().toString();

        if (cleaned.equals(reversed)) {
            IO.println(" " + input + " is a palindrome");
        } else {
            IO.println(" " + input + " is not a palindrome");
        }
    }
}