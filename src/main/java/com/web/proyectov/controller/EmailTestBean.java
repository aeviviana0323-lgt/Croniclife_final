package com.web.proyectov.controller;

import javax.inject.Inject;
import java.io.IOException;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import java.io.Serializable;

@ManagedBean(name = "emailTestBean")
@ViewScoped
public class EmailTestBean implements Serializable {

    private String destinatario = "";
    private String asunto = "";
    private String mensaje = "";

    // ⚠️ API Key y correo verificado en SendGrid
    private final EmailService emailService = new EmailService();

    public void enviarEmailPrueba() throws IOException {
        boolean ok = emailService.enviarEmail(destinatario, asunto, mensaje);
        if (ok) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Éxito", "Correo enviado con éxito."));
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se ha podido enviar el correo."));
        }
    }

    // Getters y Setters
    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
