package stringsGFG;

public class anagram {

		public static void main(String args[]) {
			findingExtraChar("hari", "riha");
		}

		public static void findingExtraChar(String s1, String s2) {
			int sum1 = 0, sum2 = 0;

			for (char c : s1.toCharArray()) {
				sum1 += c;
			}

			for (char c : s2.toCharArray()) {
				sum2 += c;
			}

			if(sum1==sum2) {
				System.out.println("true");
			}
			else {
				System.out.println("false");
			}

		}

	}

