import java.util.*;

public class ReverseWords {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int end = s.length() - 1;

        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) == ' ') {

                // Print the word from i+1 to end
                for (int j = i + 1; j <= end; j++) {
                    System.out.print(s.charAt(j));
                }

                System.out.print(" ");

                end = i - 1;
            }
        }

        // Print the first word
        for (int j = 0; j <= end; j++) {
            System.out.print(s.charAt(j));
        }
    }
}