import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import com.google.gson.Gson;

public class MainApp {

    public static void main(String[] args) {
        try {
            String url = "https://api.open-meteo.com/v1/forecast?latitude=-6.2&longitude=106.8&hourly=temperature_2m";
            URL link = new URL(url);
            HttpURLConnection conn = (HttpURLConnection) link.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                sb.append(line);
            }

            br.close();
            conn.disconnect();

            String json = sb.toString();

            Gson gson = new Gson();
            CuacaResponse response = gson.fromJson(json, CuacaResponse.class);

            System.out.println("\n===== DATA CUACA JAKARTA (10 DATA PERTAMA) =====");
            System.out.printf("%-25s | %-10s\n", "Waktu", "Suhu (°C)");
            System.out.println("-----------------------------------------------");

            for (int i = 0; i < 10; i++) {
                System.out.printf("%-25s | %-10.2f\n",
                    response.hourly.time[i],
                    response.hourly.temperature_2m[i]
                );
            }

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}
