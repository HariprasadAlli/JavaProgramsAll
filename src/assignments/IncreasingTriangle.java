package assignments;

public class IncreasingTriangle {

		
		public static void main(String args[]) {
			IncreasingTriangleMethod();
			
		}
		
		public static void IncreasingTriangleMethod() {
			int n =5 ;
			for(int i=1; i<=n; i++) {
				for(int j=1; j<=i; j++) {
					System.out.print("* ");
				}
				System.out.println();
			}
			
		}

	}

