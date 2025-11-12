import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class ConsumirWebService {
    public static void main(String[] args) {
        try {
            String urlStr = "https://jsonplaceholder.typicode.com/posts";
            URL url = new URL(urlStr);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            int responseCode = con.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {

                // Leer respuesta en UTF-8
                StringBuilder response = new StringBuilder();
                try (BufferedReader in = new BufferedReader(
                        new InputStreamReader(con.getInputStream(), StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = in.readLine()) != null) {
                        response.append(line);
                    }
                }

                // Parsear JSON como lista
                Gson gson = new Gson();
                Type listType = new TypeToken<List<Post>>() {}.getType();
                List<Post> posts = gson.fromJson(response.toString(), listType);

                // Mostrar algunos datos
                System.out.println("Cantidad de posts: " + posts.size());
                Post first = posts.get(0);
                System.out.println("ID: " + first.id);
                System.out.println("Título: " + first.title);
                System.out.println("Cuerpo: " + first.body);

            } else {
                System.out.println("Error en la conexión. Código: " + responseCode);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// Clase para mapear cada elemento del array
class Post {
    int userId;
    int id;
    String title;
    String body;
}
