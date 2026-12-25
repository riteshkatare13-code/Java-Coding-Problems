import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class WriteBytes_4.O{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int p = sc.nextInt();
        sc.close(); // Close the scanner after use

        FileOutputStream outfile = null;
        try {
            // Open the file in append mode (true) to add content in each iteration
            outfile = new FileOutputStream("C:/Programs/table.txt", true); 
            
            for (int i = 1; i <= 10; i++) {
                String line = p + " * " + i + " = " + (p * i) + "\n"; // Create a formatted string
                byte[] tableBytes = line.getBytes(); // Convert the string to bytes
                outfile.write(tableBytes); // Write the bytes to the file
            }
            System.out.println("File is written Successfully");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
            System.exit(-1);
        } finally {
            // Ensure the file output stream is closed even if an exception occurs
            try {
                if (outfile != null) {
                    outfile.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing file: " + e.getMessage());
            }
        }
    }
}