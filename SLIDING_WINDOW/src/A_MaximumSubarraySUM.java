import java.util.Scanner;

public class A_MaximumSubarraySUM {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Array must contain at least one element.");
            return;
        }



        System.out.println("Enter " + size + " array elements:");
        int maximumSum = Integer.MIN_VALUE;
        int currentSum = 0;

        for (int index = 0; index < size; index++) {
            int value = scanner.nextInt();
            currentSum = Math.max(value, currentSum + value);
            maximumSum = Math.max(maximumSum, currentSum);
        }

        System.out.println("Maximum subarray sum: " + maximumSum);
        scanner.close();


    }
}
