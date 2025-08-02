package SelfV;

public class ReverseStringfirstletterconstant {

	public static void main(String args[]) {
		RevserStringname();
	}

	public static void RevserStringname() {
		String name = "Hari";
		String reverse = "";
		System.out.println("Inprogress");
		for (int i = name.length() - 1; i >= name.length() - 2 ; i--) {
			reverse = reverse + name.charAt(i);
		}
		System.out.println("Reversed: " + reverse);

	}

}
