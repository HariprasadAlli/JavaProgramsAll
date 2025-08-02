package assignments;

public class NumberIncreasingPyramid {
	public static void NumberIncreasingPyramid() {
		for(int i =1; i<=4; i++) {
			for(int j = 1; j<=i; j++) {
				System.out.print(j + " "); // if we put i then 1   2 2     3 3 3     4 4 4 4 
			}
			System.out.println();
		}
	}
	
	public static void main(String args[]) {
		NumberIncreasingPyramid();
	}

}
