package SelfV;

public class AdditionofTwoMatrix {

	public static void main(String args[]) {
		AdditionofTwoMatrix(3);
	}

	public static void AdditionofTwoMatrix(int n) {
				int[][] array1 = { { 1, 2, 3 }, { 4, 4, 1 }, { 5, 4, 4 } };
				int[][] array2 = { { 1, 2, 3 }, { 4, 4, 1 }, { 5, 4, 4 } };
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
				int[][] sum = new int[3][3];
				for (int i = 0; i <= n - 1; i++) {
					for(int j = 0; j<= n-1; j++) {
						sum[i][j] = array2[i][j] + array1[i][j];
				}
				}
				for (int i = 0; i <= n - 1; i++) {
					for(int j = 0; j<= n-1; j++) {
						System.out.print(sum[i][j] + " ");
					}
					System.out.println();
				}
					
			}
				
		}
