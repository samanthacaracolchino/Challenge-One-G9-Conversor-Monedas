    import com.google.gson.Gson;

    import java.net.URI;
    import java.net.http.HttpClient;
    import java.net.http.HttpRequest;
    import java.net.http.HttpResponse;

    public class ConsultaMoneda {
        public Moneda consultaTasaDeCambio(String monedaBase, String monedaDestino){

            System.out.println("Generando URL para: " + monedaBase + " -> " + monedaDestino);

            URI direccion = GenerarApi.crearURL(monedaBase, monedaDestino);

            System.out.println("URL generada: " + direccion);

            HttpClient client = HttpClient.newHttpClient();
            
            HttpRequest request = HttpRequest.newBuilder()
            .uri(direccion)
            .build();

            System.out.println("Enviando solicitud HTTP...");

            try {
                HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());


                System.out.println("Respuesta recibida de la API:");
                System.out.println(response.body());

                //Convertir Json
                return new Gson().fromJson(response.body(), Moneda.class);


            } catch (Exception e) {
                System.out.println("Error durante la conexión con la API:");
                e.printStackTrace();
                throw new RuntimeException("Error al consultar la API", e);
            }

        }
    }
