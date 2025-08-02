package SelfV;

public class SumoFFirstAndLastRowsColumnsRandomNum {
		public static void main(String args[]) {
			SumOfFirstLastColumsAndRowMethod(3);
		}

	public static void SumOfFirstLastColumsAndRowMethod(int n) {
		int[][] array = {{1, 2, 3}, {4, 4, 1}, {5, 4, 4}};
		int sum = 0;
		for(int i = 0; i<=n-1; i++) {
			for(int j = 0; j<=n-1; j++) {
				System.out.print(array[i][j]+ " ");
			}
			System.out.println();
		}
		for(int i = 0; i<=n-1; i++) {
			for(int j = 0; j<=n-1; j++) {
				sum = sum + array[i][j];
			}
		}
		System.out.print(sum);
	}
	
}



