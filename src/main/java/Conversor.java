public class Conversor {
    private final ApiService apiService = new ApiService();

    public double convertir(String monedaOrigen, String monedaDestino, double cantidad) throws Exception {
        double tasaCambio = apiService.obtenerTasaCambio(monedaOrigen, monedaDestino);
        return cantidad * tasaCambio;
    }
}