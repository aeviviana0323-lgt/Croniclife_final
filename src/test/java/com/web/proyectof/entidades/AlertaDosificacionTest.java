package com.web.proyectof.entidades;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class AlertaDosificacionTest {
    @Test
    public void testConstructorConParametros() {
        Date fecha = new Date();
        AlertaDosificacion alerta = new AlertaDosificacion(
                1,
                10,
                20,
                fecha,
                "URGENTE",
                "1 tableta",
                "ACTIVA",
                "Tomar después de comer"
        );
        assertEquals(Integer.valueOf(1), alerta.getIdAlerta());
        assertEquals(10, alerta.getIdPaciente());
        assertEquals(20, alerta.getIdMedicamento());
        assertEquals(fecha, alerta.getFechaAlerta());
        assertEquals("URGENTE", alerta.getTipoAlerta());
        assertEquals("1 tableta", alerta.getDosisRecomendada());
        assertEquals("ACTIVA", alerta.getEstadoAlerta());
        assertEquals("Tomar después de comer", alerta.getComentarios());
    }
    @Test
    public void testSettersYGetters() {
        AlertaDosificacion alerta = new AlertaDosificacion();
        Date fecha = new Date();
        alerta.setIdAlerta(5);
        alerta.setIdPaciente(100);
        alerta.setIdMedicamento(200);
        alerta.setFechaAlerta(fecha);
        alerta.setTipoAlerta("NORMAL");
        alerta.setDosisRecomendada("3 ml");
        alerta.setEstadoAlerta("INACT");
        alerta.setComentarios("Revisar al paciente");
        assertEquals(Integer.valueOf(5), alerta.getIdAlerta());
        assertEquals(100, alerta.getIdPaciente());
        assertEquals(200, alerta.getIdMedicamento());
        assertEquals(fecha, alerta.getFechaAlerta());
        assertEquals("NORMAL", alerta.getTipoAlerta());
        assertEquals("3 ml", alerta.getDosisRecomendada());
        assertEquals("INACT", alerta.getEstadoAlerta());
        assertEquals("Revisar al paciente", alerta.getComentarios());
    }
    @Test
    public void testEqualsYHashCode() {
        AlertaDosificacion a1 = new AlertaDosificacion(1);
        AlertaDosificacion a2 = new AlertaDosificacion(1);
        AlertaDosificacion a3 = new AlertaDosificacion(2);
        assertTrue(a1.equals(a2));
        assertEquals(a1.hashCode(), a2.hashCode());
        assertFalse(a1.equals(a3));
        assertNotEquals(a1.hashCode(), a3.hashCode());
    }
    @Test
    public void testToString() {
        AlertaDosificacion alerta = new AlertaDosificacion(7);
        String texto = alerta.toString();
        assertNotNull(texto);
        assertTrue(texto.contains("idAlerta=7"));
    }
}