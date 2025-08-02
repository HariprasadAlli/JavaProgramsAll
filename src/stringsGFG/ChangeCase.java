package stringsGFG;

import java.util.Scanner;

public class ChangeCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        sc.close();

        System.out.println(capitalizeFirstLetter(s));
        System.out.println(s.toUpperCase());
    }

    public static String capitalizeFirstLetter(String str) {
        if (str == null || str.isEmpty()) {
            return str;  // Return as is if null or empty
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
