import java.io.*;
import java.text.*;
import java.util.*;
import java.net.*;

public class MyConcurrentServer2 {
    public static void main(String args[]) throws Exception {
        ServerSocket ss = new ServerSocket(5096);
        System.out.println("Server started on port 5096...");
        while (true) {
            Socket s = null;
            try {
                s = ss.accept();
                System.out.println("A new Client is connected : " + s);
                DataInputStream dis = new DataInputStream(s.getInputStream());
                DataOutputStream dos = new DataOutputStream(s.getOutputStream());
                
                Thread t = new ClientHandler(s, dis, dos);
                t.start();
            } catch (Exception e) {
                if (s != null) s.close();
                e.printStackTrace();
            }
        }
    }
}

class ClientHandler extends Thread {
    SimpleDateFormat fordate = new SimpleDateFormat("yyyy-MM-dd");
    SimpleDateFormat fortime = new SimpleDateFormat("HH:mm:ss");
    final DataInputStream dis;
    final DataOutputStream dos;
    final Socket s;

    public ClientHandler(Socket s, DataInputStream dis, DataOutputStream dos) {
        this.s = s;
        this.dis = dis;
        this.dos = dos;
    }

    private String getWeatherData() {
        try {
            // FIXED: Added full API endpoint for Nagpur, Maharashtra
            String urlString = "api.open-meteo.com";
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            if (conn.getResponseCode() != 200) {
                return "Error: Weather API returned code " + conn.getResponseCode();
            }

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) content.append(line);
            in.close();

            String response = content.toString();
            String temp = "N/A", wind = "N/A";

            // Manual JSON parsing for temperature
            int tIdx = response.indexOf("\"temperature\":");
            if (tIdx != -1) {
                int start = tIdx + 14;
                temp = response.substring(start, response.indexOf(",", start));
            }
            
            // Manual JSON parsing for windspeed
            int wIdx = response.indexOf("\"windspeed\":");
            if (wIdx != -1) {
                int start = wIdx + 12;
                wind = response.substring(start, response.indexOf(",", start));
            }

            return "Climate in Nagpur: " + temp + "°C, Wind: " + wind + " km/h";
        } catch (Exception e) {
            return "Error: Unable to reach weather service.";
        }
    } 

    public void run() {
        String received;
        while (true) {
            try {
                dos.writeUTF("\nWhat Do You Want? [Date | Time | Climate]\nType Exit to Terminate");
                received = dis.readUTF();

                if (received.equalsIgnoreCase("Exit")) {
                    System.out.println("Closing connection for " + this.s);
                    this.s.close();
                    break;
                }

                Date date = new Date();
                switch (received) {
                    case "Date":
                        dos.writeUTF(fordate.format(date));
                        break;
                    case "Time":
                        dos.writeUTF(fortime.format(date));
                        break;
                    case "Climate":
                        dos.writeUTF(getWeatherData());
                        break;
                    default:
                        dos.writeUTF("Invalid Input!");
                        break;
                }
            } catch (Exception e) {
                break;
            }
        }
        try {
            this.dis.close();
            this.dos.close();
        } catch (IOException e) { e.printStackTrace(); }
    }
}
