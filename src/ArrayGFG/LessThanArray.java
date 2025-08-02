package ArrayGFG;

public class LessThanArray {
	public static void PrintLessthanSix() {
		int[] array = {54, 43, 2, 1, 5};
		int k = 6;
		
		for(int i=0; i< array.length; i++) {
			if(array[i]<6) {
				System.out.println(array[i]);
			}
		}
	}
	
	public static void main(String args[]) {
		PrintLessthanSix();
	}

}
