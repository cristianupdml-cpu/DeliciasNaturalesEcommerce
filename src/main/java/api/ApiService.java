package api;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiService {


    public void obtenerDatos() {
        System.out.println("ENTRANDO A LA API...");

        try {
            URL url = new URL("https://nominatim.openstreetmap.org/search?q=Bogota&format=json");

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            conn.setRequestProperty("User-Agent", "DeliciasNaturalesApp/1.0 (cristian)");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );

            String linea;
            StringBuilder response = new StringBuilder();

            while ((linea = reader.readLine()) != null) {
                response.append(linea);
            }

            reader.close();

            System.out.println("Respuesta API:");
            System.out.println(response.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}