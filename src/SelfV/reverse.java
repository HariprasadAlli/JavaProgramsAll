package SelfV;

public class reverse {
	
	public static void main(String args[]) {

		int ans = firstDigit(123);
		System.out.println(ans);
}
	
	public static int firstDigit(int n) {
	    // Ensure the number is positive
	    n = Math.abs(n);
	    
	    // Keep dividing n by 10 until it becomes a single digit
	    while (n >=9) {
	        n = n / 10;
	    }
	    
	    // At this point, n will be the first digit
	    return n;
	}

}