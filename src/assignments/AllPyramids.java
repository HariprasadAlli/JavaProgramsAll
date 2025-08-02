package assignments;

public class AllPyramids {

	public static void main(String args[]) {
		RightHalfPyramidmethod();
		ReverseRightHalfPyramidmethod();
		leftHalfPyramidmethod();
		ReverseleftHalfPyramidmethod();
		
	}
	
	public static void RightHalfPyramidmethod() {
		int n = 5;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();

		}
	}

	public static void ReverseRightHalfPyramidmethod() {
		int n = 5;
		for (int i = 1; i <= n; i++) {
			for (int j = i; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();

		}
	}


	public static void leftHalfPyramidmethod() {
		int n = 5;
		for (int i = 1; i <= n; i++) {
			for (int j = i; j <= n; j++) {
				System.out.print("  ");
			}

			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();

		}
	}

	public static void ReverseleftHalfPyramidmethod() {
		int n = 5;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("  ");
			}

			for (int j = i; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();

		}
	}

	
}
