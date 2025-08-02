package stringsGFG;

public class ExtraCharater {

	public static void main(String args[]) {
		System.out.println(findingExtraChar("Hari", "Harii"));
	}

	public static char findingExtraChar(String s1, String s2) {
		int sum1 = 0, sum2 = 0;

		for (char c : s1.toCharArray()) {
			sum1 += c;
		}

		for (char c : s2.toCharArray()) {
			sum2 += c;
		}

		return (char) (sum2 - sum1);

	}

}
