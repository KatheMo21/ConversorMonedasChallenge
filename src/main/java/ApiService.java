import com.google.gson.Gson;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiService {
    private final String API_KEY = "34d5be5f17461487ba5dc2c4";

    public double obtenerTasaCambio(String base, String destino) throws Exception {
        String urlStr = String.format("https://v6.exchangerate-api.com/v6/%s/latest/%s", API_KEY, base);
        URL url = new URL(urlStr);
        HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
        conexion.setRequestMethod("GET");

        if (conexion.getResponseCode() != 200) {
            throw new RuntimeException("Error al conectar con la API: " + conexion.getResponseCode());
        }

        InputStreamReader lector = new InputStreamReader(conexion.getInputStream());
        ModeloRespuesta respuesta = new Gson().fromJson(lector, ModeloRespuesta.class);
        lector.close();

        return respuesta.conversion_rates.get(destino);
    }
}