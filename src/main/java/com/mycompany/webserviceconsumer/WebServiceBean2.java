package com.mycompany.webserviceconsumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import javax.annotation.PostConstruct;
import javax.enterprise.context.SessionScoped;
import javax.inject.Named;
import javax.net.ssl.HttpsURLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * Segundo bean de ejemplo (JSONPlaceholder /todos)
 */
@Named("webServiceBean2")
@SessionScoped
public class WebServiceBean2 implements Serializable {

    private List<Tarea> tareaList = new ArrayList<>();

    public List<Tarea> getTareaList() {
        return tareaList;
    }
    public void setTareaList(List<Tarea> tareaList) {
        this.tareaList = tareaList;
    }

    @PostConstruct
    public void init() {
        // TLS 1.2 por compatibilidad si se ejecuta en Java 8
        System.setProperty("https.protocols", "TLSv1.2");
        callWebService();
    }

    public void callWebService() {
        HttpsURLConnection con = null;
        BufferedReader in = null;

        try {
            String urlStr = "https://jsonplaceholder.typicode.com/todos";

            URL url = new URL(urlStr);
            con = (HttpsURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.setRequestProperty("Accept", "application/json");
            con.setRequestProperty("User-Agent", "SITEA-WebConsumer/1.0");
            con.setConnectTimeout(30000);
            con.setReadTimeout(30000);

            int responseCode = con.getResponseCode();
            if (responseCode == 200) {
                in = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
                ObjectMapper objectMapper = new ObjectMapper();
                tareaList = objectMapper.readValue(
                        in,
                        objectMapper.getTypeFactory().constructCollectionType(List.class, Tarea.class)
                );
            } else {
                System.err.println("⚠️ Error en la respuesta HTTP: " + responseCode);
                tareaList = new ArrayList<>();
            }
        } catch (Exception e) {
            e.printStackTrace();
            tareaList = new ArrayList<>();
        } finally {
            try { if (in != null) in.close(); } catch (Exception ignore) {}
            if (con != null) con.disconnect();
        }
    }
}
