package assignments;

public class NumberIncreasingReversePyramid {
	public static void NumberIncreasingPyramid() {
		for(int i =1; i<=4; i++) {
			for(int j = i; j<=4; j++) {
				System.out.print(j + " "); // if we put i then 1   2 2     3 3 3     4 4 4 4 
			}
			System.out.println();
		}
	}
	
	public static void main(String args[]) {
		NumberIncreasingPyramid();
	}

}
