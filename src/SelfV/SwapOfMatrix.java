package SelfV;

public class SwapOfMatrix {

	public static void main(String args[]) {
		AdditionofTwoMatrix(3);
	}

	public static void AdditionofTwoMatrix(int n) {
		int[][] array1 = { { 1, 1, 1 }, { 2, 2, 2 }, { 3, 3, 3 } };
		int[][] array2 = { { 4, 4, 4 }, { 5, 5, 5 }, { 6, 6, 6 } };
		for (int i = 0; i <= n - 1; i++) {
			for (int j = 0; j <= n - 1; j++) {
				System.out.print(array1[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println();
		for (int i = 0; i <= n - 1; i++) {
			for (int j = 0; j <= n - 1; j++) {
				System.out.print(array2[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println();
		int[][] sum = new int[3][3];
		for (int i = 0; i <= n - 1; i++) {
			for (int j = 0; j <= n - 1; j++) {
				sum[i][j] = array1[i][j];
				array1[i][j] = array2[i][j];
				array2[i][j] = sum[i][j];
			}
		}
		
		for (int i = 0; i <= n - 1; i++) {
			for (int j = 0; j <= n - 1; j++) {
				System.out.print(array1[i][j] + " ");
			}
			System.out.println();
		}
		for (int i = 0; i <= n - 1; i++) {
			for (int j = 0; j <= n - 1; j++) {
				System.out.print(array2[i][j] + " ");
			}
			System.out.println();
		}

	}

}
