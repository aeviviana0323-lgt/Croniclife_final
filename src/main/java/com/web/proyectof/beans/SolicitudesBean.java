package com.web.proyectof.beans;

import com.web.proyectof.entidades.Solicitudes;
import com.web.proyectof.services.SolicitudesFacadeLocal;
import org.primefaces.model.chart.BarChartModel;
import org.primefaces.model.chart.ChartSeries;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import java.io.Serializable;
import java.io.OutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// OpenPDF
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

@ManagedBean(name = "solicitudesBean")
@ViewScoped
public class SolicitudesBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private SolicitudesFacadeLocal solicitudesFacadeLocal;

    private List<Solicitudes> solicitudesList = new ArrayList<>();
    private BarChartModel barModel;

    // PNG (dataURL base64) del chart recibido desde la vista
    private String chartBase64;

    @PostConstruct
    public void init() {
        loadSolicitudes();
    }

    public void loadSolicitudes() {
        try {
            List<Solicitudes> data = (solicitudesFacadeLocal != null)
                    ? solicitudesFacadeLocal.findAll()
                    : new ArrayList<>();
            this.solicitudesList = (data != null) ? data : new ArrayList<>();
            buildBarChart();
        } catch (Exception e) {
            e.printStackTrace();
            this.solicitudesList = new ArrayList<>();
            buildBarChart();
        }
    }

    public BarChartModel getBarModel() {
        if (barModel == null) {
            barModel = new BarChartModel();
        }
        return barModel;
    }

    private void buildBarChart() {
        barModel = new BarChartModel();
        ChartSeries serie = new ChartSeries();
        serie.setLabel("Solicitudes");

        Map<String, Long> conteo = new LinkedHashMap<>();
        if (solicitudesList != null) {
            conteo = solicitudesList.stream()
                    .map(s -> {
                        String c = (s != null && s.getCiudad() != null) ? s.getCiudad().trim() : "";
                        return c.isEmpty() ? "N/D" : c;
                    })
                    .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()));
        }

        for (Map.Entry<String, Long> e : conteo.entrySet()) {
            serie.set(e.getKey(), e.getValue().intValue());
        }

        barModel.addSeries(serie);
        barModel.setTitle("Solicitudes por Ciudad");
        barModel.setLegendPosition("ne");
        barModel.setAnimate(true);
    }

    public int countSolicitudesByCiudad(String ciudad) {
        if (solicitudesList == null) return 0;
        String target = (ciudad == null) ? "" : ciudad.trim();
        return (int) solicitudesList.stream()
                .map(s -> (s != null && s.getCiudad() != null) ? s.getCiudad().trim() : "")
                .filter(c -> c.equals(target))
                .count();
    }

    public List<String> getCiudades() {
        if (solicitudesList == null) return new ArrayList<>();
        return solicitudesList.stream()
                .map(s -> (s != null && s.getCiudad() != null) ? s.getCiudad().trim() : "")
                .filter(c -> !c.isEmpty())
                .distinct()
                .collect(Collectors.toList());
    }

    public List<Solicitudes> getSolicitudesList() {
        return (solicitudesList != null) ? solicitudesList : new ArrayList<>();
    }

    // ======== EXPORTACIÓN A PDF DEL GRÁFICO ========

    public String getChartBase64() {
        return chartBase64;
    }

    public void setChartBase64(String chartBase64) {
        this.chartBase64 = chartBase64;
    }

    /**
     * Genera un PDF con OpenPDF desde la imagen base64 del chart.
     * Debe llamarse mediante submit NO-AJAX.
     */
    public String exportarPdf() {
        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();

        try {
            if (chartBase64 == null || !chartBase64.startsWith("data:image")) {
                return null;
            }

            String base64 = chartBase64.substring(chartBase64.indexOf(',') + 1);
            byte[] imageBytes = Base64.getDecoder().decode(base64);

            ec.responseReset();
            ec.setResponseContentType("application/pdf");
            String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            ec.setResponseHeader("Content-Disposition", "attachment; filename=Grafico_Solicitudes_" + ts + ".pdf");

            OutputStream out = ec.getResponseOutputStream();

            Document doc = new Document(PageSize.A4.rotate(), 36, 36, 36, 36);
            PdfWriter.getInstance(doc, out);
            doc.open();

            doc.add(new Paragraph("Solicitudes por Ciudad"));
            doc.add(new Paragraph("Generado: " +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))));
            doc.add(new Paragraph(" "));

            Image img = Image.getInstance(imageBytes);
            float maxW = PageSize.A4.rotate().getWidth() - doc.leftMargin() - doc.rightMargin();
            float maxH = PageSize.A4.rotate().getHeight() - doc.topMargin() - doc.bottomMargin() - 40;
            img.scaleToFit(maxW, maxH);
            img.setAlignment(Image.MIDDLE);
            doc.add(img);

            doc.close();
            fc.responseComplete();
        } catch (IOException | DocumentException e) {
            e.printStackTrace();
        }
        return null;
    }
}
