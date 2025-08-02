package stringsGFG;

public class SliceStringFirstandLast {
	
	public static void main(String args[]) {
		slice();
	}

	public static void slice() {

		String str = "Hello";
		for(int i = 0 ; i < str.length(); i++) {
			if(i != 0 && i != str.length()-1) {
				System.out.println(str.charAt(i));
			}
		}
	}

}
