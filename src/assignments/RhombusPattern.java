package assignments;

public class RhombusPattern {
	public static void main(String args[]) {
		RhombusPatternMethod(4);
	}
	
	public static void RhombusPatternMethod(int n) {
		for(int i = 1; i<=n; i++) {
			for(int j = 1; j<=i; j++) {
				System.out.print(" ");
			}
			for(int j = 1; j<=n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
	}

}
