package stringsGFG;

import java.util.HashSet;
import java.util.Scanner;

public class Pangram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);// Thequickbrownfoxjumpsoverthelazydog
        System.out.println("Enter the string:");
        String input = sc.nextLine().toLowerCase();  // Convert to lowercase for uniformity
        if (isPangram(input)) {
            System.out.println("Pangram");
        } else {
            System.out.println("Not a Pangram");
        }
        sc.close();
    }

    public static boolean isPangram(String str) {
        HashSet<Character> letters = new HashSet<>();
        
        for (char ch : str.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {  // Only consider lowercase letters
                letters.add(ch);
            }
        }

        return letters.size() == 26;  // If size is 26, it means all letters are present
    }
}
