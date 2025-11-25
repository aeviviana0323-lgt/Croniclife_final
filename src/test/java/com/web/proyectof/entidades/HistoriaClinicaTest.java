package com.web.proyectof.entidades;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class HistoriaClinicaTest {
    @Test
    public void testConstructorVacio() {
        HistoriaClinica historia = new HistoriaClinica();
        assertNotNull(historia);
    }
    @Test
    public void testConstructorConParametros() {
        HistoriaClinica historia = new HistoriaClinica(
                1,
                "Paciente con historial de alergias"
        );
        assertEquals((Integer) 1, historia.getIdHistoriaClinica());
        assertEquals("Paciente con historial de alergias", historia.getObservaciones());
    }
    @Test
    public void testGettersSetters() {
        HistoriaClinica historia = new HistoriaClinica();
        historia.setIdHistoriaClinica(2);
        historia.setObservaciones("Sin antecedentes relevantes");
        assertEquals((Integer) 2, historia.getIdHistoriaClinica());
        assertEquals("Sin antecedentes relevantes", historia.getObservaciones());
    }
    @Test
    public void testEquals() {
        HistoriaClinica h1 = new HistoriaClinica();
        HistoriaClinica h2 = new HistoriaClinica();
        h1.setIdHistoriaClinica(1);
        h2.setIdHistoriaClinica(1);
        assertTrue(h1.equals(h2));
        assertTrue(h2.equals(h1));
    }
    @Test
    public void testEqualsNotSame() {
        HistoriaClinica h1 = new HistoriaClinica();
        HistoriaClinica h2 = new HistoriaClinica();
        h1.setIdHistoriaClinica(1);
        h2.setIdHistoriaClinica(2);
        assertFalse(h1.equals(h2));
    }
    @Test
    public void testHashCode() {
        HistoriaClinica h1 = new HistoriaClinica();
        HistoriaClinica h2 = new HistoriaClinica();
        h1.setIdHistoriaClinica(10);
        h2.setIdHistoriaClinica(10);
        assertEquals(h1.hashCode(), h2.hashCode());
    }
    @Test
    public void testToString() {
        HistoriaClinica historia = new HistoriaClinica();
        historia.setIdHistoriaClinica(99);
        String esperado = "com.web.proyectof.entidades.HistoriaClinica[ idHistoriaClinica=99 ]";
        assertEquals(esperado, historia.toString());
    }
}