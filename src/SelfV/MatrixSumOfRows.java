package SelfV;

public class MatrixSumOfRows {
	public static void main(String args[]) {
		MatrixSumOfRows(3);
	}

	public static void MatrixSumOfRows(int n) {
		int[][] array = { { 1, 2, 3 }, { 4, 4, 1 }, { 5, 4, 4 } };
		for (int i = 0; i <= n - 1; i++) {
			for (int j = 0; j <= n - 1; j++) {
				System.out.print(array[i][j] + " ");
			}
			System.out.println();
		}
		int First_Row_sum = 0;
		int row = 0;
		for (int i = 0; i <= n - 1; i++) {
			First_Row_sum += array[row][i];
		}
		System.out.println(First_Row_sum);
	}
}