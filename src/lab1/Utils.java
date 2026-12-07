package lab1;

import java.util.Scanner;

public class Utils {
    private static final Scanner sc = new Scanner(System.in);

    public int getInt(String prompt) {
        System.out.println(prompt);
        int userInput = sc.nextInt();
        sc.nextLine();
        return userInput;
    }

    public String getString(String prompt) {
        System.out.println(prompt);
        return sc.nextLine();

    }
}
