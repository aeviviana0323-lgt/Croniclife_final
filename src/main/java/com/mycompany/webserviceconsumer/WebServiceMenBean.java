package com.mycompany.webserviceconsumer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.annotation.PostConstruct;
import javax.enterprise.context.SessionScoped;
import javax.inject.Named;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

@Named("webServiceMenBean")
@SessionScoped
public class WebServiceMenBean implements Serializable {

    private List<IndicadorSaludDto> serie = new ArrayList<>();
    private String mensajeEstado = "Inicial";
    private int cantidadRegistros = 0;

    public List<IndicadorSaludDto> getSerie() { return serie; }
    public String getMensajeEstado() { return mensajeEstado; }
    public int getCantidadRegistros() { return cantidadRegistros; }

    @PostConstruct
    public void init() {
        try {
            consultarIndicadorDiabetesCOL();
        } catch (Throwable t) {
            t.printStackTrace();
            mensajeEstado = "Error en init: " + t.getClass().getSimpleName() + " - " + String.valueOf(t.getMessage());
            serie = new ArrayList<>();
            cantidadRegistros = 0;
        }
    }

    public void consultarIndicadorDiabetesCOL() {
        HttpURLConnection con = null;
        BufferedReader in = null;

        try {
            mensajeEstado = "Consultando...";
            String urlStr = "http://api.worldbank.org/v2/country/COL/indicator/SH.STA.DIAB.ZS?format=json&per_page=70";
            URL url = new URL(urlStr);

            con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.setRequestProperty("Accept", "application/json");
            con.setRequestProperty("User-Agent", "SITEA-WebConsumer/1.0");
            con.setConnectTimeout(30000);
            con.setReadTimeout(30000);

            int code = con.getResponseCode();
            if (code == HttpURLConnection.HTTP_OK) {
                in = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
                ObjectMapper om = new ObjectMapper();
                JsonNode root = om.readTree(in);

                // Respuesta WB = [meta, data[]]
                JsonNode data = (root != null && root.size() > 1) ? root.get(1) : null;

                serie = new ArrayList<>();
                if (data != null && data.isArray()) {
                    for (JsonNode row : data) {
                        String year = row.get("date").asText();
                        JsonNode v = row.get("value");
                        Double value = (v == null || v.isNull()) ? null : v.asDouble();
                        // sólo agrega si hay dato
                        if (value != null) {
                            serie.add(new IndicadorSaludDto(year, value));
                        }
                    }
                }

                cantidadRegistros = serie.size();
                mensajeEstado = "OK - " + cantidadRegistros + " registros cargados";
            } else {
                mensajeEstado = "Error HTTP " + code;
                serie = new ArrayList<>();
                cantidadRegistros = 0;
            }
        } catch (Throwable t) {
            t.printStackTrace();
            mensajeEstado = "Error: " + t.getClass().getSimpleName() + " - " + String.valueOf(t.getMessage());
            serie = new ArrayList<>();
            cantidadRegistros = 0;
        } finally {
            try { if (in != null) in.close(); } catch (Exception ignore) {}
            if (con != null) con.disconnect();
        }
    }

    public void refrescar() {
        consultarIndicadorDiabetesCOL();
    }
}
