import java.io.*;
import java.net.*;
import java.util.*;

public class AdvancedHttpDemo {
    public static void main(String[] args) {
        HttpURLConnection huc = null;
        try {
            // 1. Initialize URL
            URL url = new URL("https://ghrietn.cybervidya.net/login");
            huc = (HttpURLConnection) url.openConnection();

            // 2. Set Request Method and Timeouts
            huc.setRequestMethod("GET");
            huc.setConnectTimeout(5000); // 5 seconds to connect
            huc.setReadTimeout(5000);    // 5 seconds to read data

            // 3. Set Custom Request Headers (Spoofing a browser)
            huc.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)");
            huc.setRequestProperty("Accept", "text/html,application/xhtml+xml");

            // 4. Check Response Code
            int status = huc.getResponseCode();
            System.out.println("Response Code: " + status + " " + huc.getResponseMessage());

            if (status == HttpURLConnection.HTTP_OK) { // 200 OK
                // 5. Iterate through all Response Headers
                System.out.println("\n--- Response Headers ---");
                Map<String, List<String>> headerFields = huc.getHeaderFields();
                for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                    System.out.println(entry.getKey() + ": " + entry.getValue());
                }

                // 6. Read the Response Body (First 5 lines as an example)
                System.out.println("\n--- Content Preview ---");
                try (BufferedReader in = new BufferedReader(new InputStreamReader(huc.getInputStream()))) {
                    String inputLine;
                    //int lineCount = 0;
                    while ((inputLine = in.readLine()) != null) {
                        System.out.println(inputLine);
                        //lineCount++;
                    }
                }
            } else {
                System.out.println("Error: Could not retrieve content. Status: " + status);
            }

        } catch (SocketTimeoutException e) {
            System.err.println("The connection timed out.");
        } catch (IOException e) {
            System.err.println("Network error: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 7. Always disconnect to release resources
            if (huc != null) {
                huc.disconnect();
            }
        }
    }
}
