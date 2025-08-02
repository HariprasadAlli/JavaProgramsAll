package assignments;

public class PascalsTriangle {
	public static void main(String args[]) {
		PascalsTriangleMethod();
	}

	public static void PascalsTriangleMethod() {
		int n = 4;
		for (int i = 0; i < n; i++) {
			for (int j = i;  j < n ; j++) {
				System.out.print(" ");
			}
			int number = 1;
			for (int k = 0; k <= i; k++) {
				System.out.print(number + " ");
				number = number * (i - k) / (k + 1);
			}
			System.out.println();
		}

	}

}