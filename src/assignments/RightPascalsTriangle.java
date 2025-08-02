package assignments;

public class RightPascalsTriangle {
	public static void main(String args[]) {
		RightPascalsTriangleMethod();
	}
	public static void RightPascalsTriangleMethod() {
		int n=4;
		for(int i = 1; i<=n; i++) {
			for(int j = 1; j<i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
			for(int i = n; i>=1; i--) {
				for(int j = 1; j<=i; j++) {
					System.out.print("* ");
				}
				System.out.println();
				
			}
			
		
		
	}

}
