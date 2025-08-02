package SelfV;

public class ReverseString {
	
	public static void main(String args[]) {
		RevserStringname("Hari");
	}
	
	public static void RevserStringname(String name) {
		String reverse = "";
		System.out.println("Inprogress");
		for(int i = name.length()-1; i >= 0; i--) {
			reverse = reverse + name.charAt(i);
		}
		System.out.println(reverse);
		
	}

}
