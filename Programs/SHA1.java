import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class SHA1 {
   public static String sha1(String message) {
      try {
         // generate a MessageDigest object here
         MessageDigest md = MessageDigest.getInstance("SHA-1");

         // then update the digest
         md.update(message.getBytes());

         // the digest bytes
         byte[] digestBytes = md.digest();

         // change the bytes to hexadecimal
         StringBuilder sb = new StringBuilder();
         for (byte b : digestBytes) {
            sb.append(String.format("%02x", b));
         }

         return sb.toString();
      } catch (NoSuchAlgorithmException e) {
         e.printStackTrace();
         return null;
      }
   }

   public static void main(String[] args) {
	   Scanner sc = new Scanner(System.in);
	   System.out.print("Enter Message To Encrypt : ");
      // execute the function
      String message = sc.nextLine();
      String sha1Hash = sha1(message);
      System.out.println("SHA-1 hash: " + sha1Hash);
   }
}