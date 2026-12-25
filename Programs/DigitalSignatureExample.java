import java.security.*;
import java.util.Base64;
import java.util.Scanner;

public class DigitalSignatureExample {
    public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
        // 1. Generate an RSA Key Pair (2048 bits is standard)
        KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance("RSA");
        keyPairGen.initialize(2048, new SecureRandom()); // Use SecureRandom for strong keys
        KeyPair pair = keyPairGen.generateKeyPair();
        PrivateKey privateKey = pair.getPrivate();
        PublicKey publicKey = pair.getPublic();

        // Data to sign
		System.out.print("Enter The Message To Sign : ");
        String message = sc.nextLine();

        // 2. Sign the data with the Private Key
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initSign(privateKey);
        signature.update(message.getBytes("UTF-8"));
        byte[] digitalSignature = signature.sign();
        String signatureString = Base64.getEncoder().encodeToString(digitalSignature);
        System.out.println("Digital Signature: " + signatureString);

        // 3. Verify the signature with the Public Key
        Signature verifier = Signature.getInstance("SHA256withRSA");
        verifier.initVerify(publicKey);
        verifier.update(message.getBytes("UTF-8"));
        boolean isValid = verifier.verify(digitalSignature);
        System.out.println("Signature Valid: " + isValid); // Should be true
    }
}
