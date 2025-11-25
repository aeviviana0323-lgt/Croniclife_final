package com.web.proyectof.entidades;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class CitaTest {
    @Test
    public void testConstructorYGetters() {
        Date fecha = new Date();
        Cita cita = new Cita(1, fecha, "Consulta", "Virtual", "Activa");
        assertEquals(Integer.valueOf(1), cita.getIdCita());
        assertEquals(fecha, cita.getFechaCita());
        assertEquals("Consulta", cita.getTipoCita());
        assertEquals("Virtual", cita.getModoCita());
        assertEquals("Activa", cita.getEstadoCita());
    }
    @Test
    public void testSetters() {
        Cita cita = new Cita();
        Date fecha = new Date();
        cita.setIdCita(10);
        cita.setFechaCita(fecha);
        cita.setTipoCita("Control");
        cita.setModoCita("Presencial");
        cita.setEstadoCita("Pendiente");
        cita.setObservaciones("Paciente con síntomas leves");
        assertEquals(Integer.valueOf(10), cita.getIdCita());
        assertEquals(fecha, cita.getFechaCita());
        assertEquals("Control", cita.getTipoCita());
        assertEquals("Presencial", cita.getModoCita());
        assertEquals("Pendiente", cita.getEstadoCita());
        assertEquals("Paciente con síntomas leves", cita.getObservaciones());
    }
    @Test
    public void testEqualsAndHashCode() {
        Cita c1 = new Cita(5);
        Cita c2 = new Cita(5);
        Cita c3 = new Cita(7);
        assertTrue(c1.equals(c2));
        assertEquals(c1.hashCode(), c2.hashCode());
        assertFalse(c1.equals(c3));
        assertNotEquals(c1.hashCode(), c3.hashCode());
    }
    @Test
    public void testToString() {
        Cita cita = new Cita(20);
        String resultado = cita.toString();
        assertNotNull(resultado);
        assertTrue(resultado.contains("idCita=20"));
    }
}