package com.web.proyectov.controller;

import javax.net.ssl.*;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.cert.X509Certificate;

/**
 * Servicio para enviar correos electrónicos usando la API de SendGrid.
 * La API Key se obtiene desde una variable de entorno del sistema
 * (no debe escribirse directamente en el código).
 */
public class EmailService {

    public static boolean enviarEmail(String fromEmail, String subject, String body) {
        try {
            System.out.println("fromEmail: " + fromEmail);
            System.out.println("subject: " + subject);
            System.out.println("body: " + body);

            // ✅ Desactiva validación SSL (solo si es necesario para entornos locales)
            disableSSLValidation();

            // ✅ URL del endpoint de SendGrid
            URL url = new URL("https://api.sendgrid.com/v3/mail/send");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");

            // ✅ Leer API Key desde variable de entorno (NO dejarla en el código)
            String apiKey = System.getenv("SENDGRID_API_KEY");
            if (apiKey == null || apiKey.isEmpty()) {
                System.err.println("❌ No se encontró la variable de entorno SENDGRID_API_KEY");
                return false;
            }

            conn.setRequestProperty("Authorization", "Bearer " + apiKey);

            // ✅ Dirección del destinatario
            String toEmail = "aeviviana0323@gmail.com";

            // ✅ Cuerpo del mensaje JSON
            String jsonInputString = "{"
                    + "\"personalizations\": [{ \"to\": [{ \"email\": \"" + toEmail + "\"}] }],"
                    + "\"from\": { \"email\": \"" + fromEmail + "\" },"
                    + "\"subject\": \"" + subject + "\","
                    + "\"content\": [{ \"type\": \"text/plain\", \"value\": \"" + body + "\" }]"
                    + "}";

            // Enviar solicitud
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            // Validar respuesta
            int responseCode = conn.getResponseCode();
            conn.disconnect();

            System.out.println("responseCode: " + responseCode);
            // 202 = aceptado por SendGrid
            return responseCode == 202;

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e);
            return false;
        }
    }

    private static void disableSSLValidation() {
        try {
            TrustManager[] trustAllCerts = new TrustManager[]{
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() { return null; }
                    public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                    public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                }
            };

            SSLContext sc = SSLContext.getInstance("TLS");
            sc.init(null, trustAllCerts, new java.security.SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

            // Aceptar cualquier hostname
            HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
