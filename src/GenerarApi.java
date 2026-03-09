import java.net.URI;

public class GenerarApi {

    private static final String clave = "e482fa9539ca46a37f3fa0a7";

    public static URI crearURL(String monedaBase, String monedaDestino){
        return URI.create("https://v6.exchangerate-api.com/v6/"
                + clave
                + "/pair/"
                + monedaBase
                + "/"
                + monedaDestino);
    }

}
