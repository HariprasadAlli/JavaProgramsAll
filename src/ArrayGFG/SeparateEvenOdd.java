package ArrayGFG;

import java.util.Arrays;

public class SeparateEvenOdd {

    public static void PrintSeparate() {
        int[] array = {54, 43, 2, 5, 14, 17, 18, 19};
        int[] result = new int[array.length];

        int evenIndex = 0;
        int oddIndex = 0;

        // Count even numbers to determine odd start position
        for (int num : array) {
            if (num % 2 == 0) {
                oddIndex++; // Count evens to know where odds start
            }
        }

        int oddStart = oddIndex; // Store the starting index for odd numbers

        // Separate even and odd numbers in the same array
        for (int num : array) {
            if (num % 2 == 0) {
                result[evenIndex++] = num; // Fill evens first
            } else {
            	
                result[oddStart++] = num; // Then fill odds
            }
        }

        // Print the final result
        System.out.println("Result (Even numbers first, then Odd numbers): " + Arrays.toString(result));
    }

    public static void main(String[] args) {
        PrintSeparate();
    }
}
