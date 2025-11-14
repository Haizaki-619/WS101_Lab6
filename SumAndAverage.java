import java.util.Scanner;

public class SumAndAverage {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int[] nums = new int[5];
        int sum = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter Number " + (i + 1) + " :");
            nums[i] = scan.nextInt();

        }
        scan.close();

        for (int num : nums) {
            sum += num;
        }
        double avr = (double) sum / nums.length;

        IO.println("Sum of numbers: " + sum);
        IO.println("Average of numbers: " + avr);

    }
}
