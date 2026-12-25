import java.net.URL;
import java.net.URLConnection;
import java.net.*;
import java.net.MalformedURLException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class InetAddressClass4{
    public static void main(String[] args) {

        try {
            // Create URL object
            URL url = new URL("https://ghrietn.cybervidya.net/login");

            // Open connection
            URLConnection urlcon = url.openConnection();

            // Use try-with-resources to ensure stream is closed
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(urlcon.getInputStream()))) {

                String line;
                // Read content line by line
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            }
			InetAddress ip = InetAddress.getByName("www.vulnweb.com");
		    System.out.println("Host Name : "+ip.getHostName());
		    System.out.println("IP Address : "+ip.getHostAddress());

        } catch (MalformedURLException e) {
            System.out.println("Invalid URL: " + e.getMessage());

        } catch (IOException e) {
            System.out.println("I/O Error: " + e.getMessage());
        }
    }
}
