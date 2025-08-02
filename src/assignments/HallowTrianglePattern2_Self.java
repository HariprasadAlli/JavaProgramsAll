package assignments;

public class HallowTrianglePattern2_Self {

	public static void main(String args[]) {
		HallowTrianglePatternMethod();

	}

	public static void HallowTrianglePatternMethod() {
		int n = 5;
		for (int i = 1; i <= n; i++) {
			for (int j = i; j < n; j++) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				// printing stars.
				if (k == 1 || k == n || k == 1 || k == (2 * i - 1)) {
					System.out.print("*");
				}
				// printing spaces.
				else {
					System.out.print(" ");
				}
			}

			System.out.println();
		}

	}
}
