package SelfV;

public class SumOfFirstLastColumsAndRowforonlytwo {
	public static void main(String args[]) {
		SumOfFirstLastColumsAndRowMethod(3);
	}

	public static void SumOfFirstLastColumsAndRowMethod(int n) {
		int[][] array = new int[n][n];
		int sum = 0;
		for (int i = 0; i <= n - 1; i++) {
			for (int j = 0; j <= n - 1; j++) {
				array[i][j]= 2;

			}
		}
		for (int i = 0; i <= n - 1; i++) {
			for (int j = 0; j <= n - 1; j++) {
				if (i == 0 || i == n-1 || j == 0 || j == n-1) {
					sum = sum + array[i][j];
					
				}
			}		
		}
		System.out.print(sum + " ");

	}

}
