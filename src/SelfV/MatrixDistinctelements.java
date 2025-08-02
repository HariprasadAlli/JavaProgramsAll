package SelfV;

import java.util.HashSet;

public class MatrixDistinctelements {
	public static void main(String args[]) {
		ArraySorted();
	}

	public static void ArraySorted() {
		int N = 4;
		int count = 0;
		int[][] M = { { 2, 1, 4, 3 }, { 1, 2, 3, 2 }, { 3, 6, 2, 3 }, { 5, 2, 5, 3 } };
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < N; j++) {
				System.out.print(M[i][j] + " ");
			}
			System.out.println();
		}

		// Use a HashSet to count distinct elements
        HashSet<Integer> distinctElements = new HashSet<>();
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < N; j++) {
				distinctElements.add(M[i][j]);
			}
		}
		System.out.println("Number of distinct elements: " + distinctElements.size());
	}
}