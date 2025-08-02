package SmartInterviews;

public class computeapowerb {
	
	public static void main(String args[]) {
		power(2, 3);
	}
	
	public static void power(int a, int b) {
		int result = 1;
		for(int i = 1; i<=b; i++) {
			result = result * a;
			
		}
		System.out.println(result);
	}

}
