package ArrayGFG;

public class FindDistinctinArray {
    public static int distinct(int[][] M, int N) {
        int[] freq = new int[1001]; // Assuming numbers are in range 1-1000
        int result = 0;

        // Initialize the frequency array using the first row
        for (int j = 0; j < N; j++) {
            freq[M[0][j]] = 1;
        }

        // Process the remaining rows
        for (int i = 1; i < N; i++) {
            for (int j = 0; j < N; j++) {
                // Only increment if the element appeared in all previous rows (i times)
                if (freq[M[i][j]] == i) {
                    freq[M[i][j]]++;
                }
            }
        }

        // Count elements that appear in all rows
        for (int i = 0; i < 1001; i++) {
            if (freq[i] == N) {
                result++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[][] M1 = {
            {2, 1, 4, 3},
            {1, 2, 3, 2},
            {3, 6, 2, 3},
            {5, 2, 5, 3}
        };
        System.out.println(distinct(M1, 4)); // Output: 2

        int[][] M2 = {
            {12, 1, 14, 3, 16},
            {14, 2, 1, 3, 35},
            {14, 1, 14, 3, 11},
            {14, 5, 3, 2, 1},
            {1, 18, 3, 21, 14}
        };
        System.out.println(distinct(M2, 5)); // Output: 3
    }
}
