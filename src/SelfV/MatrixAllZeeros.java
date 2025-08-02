package SelfV;

public class MatrixAllZeeros{

	public static void main(String args[]) {
		
		sqareZeroMatriMethod(3);
	}
		
		
		public static void sqareZeroMatriMethod(int n) {
		int[][] arr = new int[n][n];
		for (int i = 0; i <= n - 1; i++) {
			for (int j = 0; j <= n - 1; j++)
				System.out.print(arr[i][j] + " ");
			System.out.println();
		}

	}
}
