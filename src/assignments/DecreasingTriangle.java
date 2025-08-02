package assignments;

public class DecreasingTriangle {

	public static void main(String args[]) {
		DecreasingTriangleMethod();

	}

	public static void DecreasingTriangleMethod() {
		int n = 5;
		for (int i = 1; i <= n; i++) {
			for (int j = i; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
