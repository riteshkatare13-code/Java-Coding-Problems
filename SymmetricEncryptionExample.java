import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.Scanner;

public class SymmetricEncryptionExample {
    public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
        // 1. Generate a strong secret key (AES-256)
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256);
        SecretKey secretKey = keyGen.generateKey();

        // Data to encrypt
		System.out.print("Enter Data To Encrypt : ");
        String originalData = sc.nextLine();
		System.out.println("---Message Before Encryption---");
		System.out.println("-->"+originalData);
        
        // 2. Initialize the Cipher for encryption
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        // 3. Encrypt the data
        byte[] encryptedBytes = cipher.doFinal(originalData.getBytes("UTF-8"));
        String encryptedData = Base64.getEncoder().encodeToString(encryptedBytes);
		System.out.println("Encrypted Message :--->"+encryptedData);
        //System.out.println("Encrypted: " + encryptedData);

        // 4. Decrypt the data
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        String decryptedData = new String(decryptedBytes, "UTF-8");
		System.out.println("---Message After Decryption---");
		System.out.println("-->"+decryptedData);
        //System.out.println("Decrypted: " + decryptedData);
    }
}
