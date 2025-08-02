package assignments;

public class Squarestars {
	
	public static void main(String args[]) {
		squarestarsmethod();
		
	}
	
	public static void squarestarsmethod() {
		int n =5 ;
		for(int i=1; i<=n; i++) {
			for(int j=1; j<=n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
	}

}
