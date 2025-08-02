package assignments;

public class RightAngletriangletoleft {

	public static void main(String args[]) {
		RightAngletriangletoleftMethod();

	}

	public static void RightAngletriangletoleftMethod() {
		int n = 5;
		for(int i = 1; i<=n; i++) {
			for (int j = i; j<=n; j++) {
				System.out.print("  ");
			}
			for(int j = 1; j<=i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
