package assignments;

public class HallowHourGlassPattern {
	public static void main(String args[]) {
		HallowHourGlassPattern();
	}
	
	public static void HallowHourGlassPattern() {
		int n = 5;
		for(int i = n; i >=1; i--) {
			for(int j = i; j <= n; j++) {
				System.out.print(" ");
			}
			for(int k = 1; k <= (2*i-1); k++) {
				if(k==1 || k== (2*i-1) || i==n) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
		
		for(int i = 1; i <= n; i++) {
			for(int j = i; j <= n; j++) {
				System.out.print(" ");
			}
			for(int k = 1; k <= (2*i-1); k++) {
				if(k==1 || k== (2*i-1) || i == n) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
	}
	

}
