package Practice_problem;

import java.net.*;
import java.io.*;

public class URLConnectionDemo {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://example.com");

            URLConnection con = url.openConnection();

            BufferedReader br = new BufferedReader(
                new InputStreamReader(con.getInputStream())
            );

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
