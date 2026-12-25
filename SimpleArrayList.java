import java.util.Scanner;
import java.util.ArrayList;

import java.util.Scanner;
import java.util.ArrayList; // Import ArrayList class

class SimpleArrayList {
    public static void main(String args[]) {
        int sum = 0;
        float avg = 0;
        ArrayList<Integer> list = new ArrayList<Integer>(); // Use a descriptive name like 'list'
        System.out.println("Enter the input (non-integer to stop):"); // Clarify input instruction
        Scanner in = new Scanner(System.in);

        while (in.hasNextInt()) {
            list.add(in.nextInt());
        }

        // Handle case of no input to avoid Division by Zero
        if (list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                sum = sum + list.get(i); // Correct variable name 'sum'
            }
            avg = (float) sum / list.size(); // Type-cast sum to float for accurate division
        } else {
            System.out.println("No integers entered. Cannot calculate average.");
        }

        System.out.println("Average :" + avg);
        in.close(); // Close the scanner
    }
}