package assignments;

public class HallowreverseTrianglePattern {
	public static void main(String args[]) {
		HallowreverseTrianglePatternMethod();

	}

	public static void HallowreverseTrianglePatternMethod() {
		int n = 5;
		for (int i = n; i >= 1; i--) {
			for (int j = i; j < n; j++) {
				System.out.print(" ");
			}

			for (int k = 1; k <= (2 * i - 1); k++) {
				// printing stars.
				if (k == 1 || i == n || k == (2 * i-1)) {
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
