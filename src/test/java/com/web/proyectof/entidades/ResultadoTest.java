package com.web.proyectof.entidades;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class ResultadoTest {
    @Test
    public void testSetAndGetIdResultado() {
        Resulltado r = new Resulltado();
        r.setIdResultado(10);
        assertEquals(Integer.valueOf(10), r.getIdResultado());
    }
    @Test
    public void testSetAndGetIdPaciente() {
        Resulltado r = new Resulltado();
        r.setIdPaciente("PAC123");
        assertEquals("PAC123", r.getIdPaciente());
    }
    @Test
    public void testSetAndGetEstadoResultado() {
        Resulltado r = new Resulltado();
        r.setEstadoResultado("Positivo");
        assertEquals("Positivo", r.getEstadoResultado());
    }
    @Test
    public void testSetAndGetArchivoResultado() {
        Resulltado r = new Resulltado();
        r.setArchivoResultado("archivo.pdf");
        assertEquals("archivo.pdf", r.getArchivoResultado());
    }
    @Test
    public void testEquals() {
        Resulltado r1 = new Resulltado();
        Resulltado r2 = new Resulltado();
        r1.setIdResultado(1);
        r2.setIdResultado(1);
        assertTrue(r1.equals(r2));
    }
    @Test
    public void testNotEquals() {
        Resulltado r1 = new Resulltado();
        Resulltado r2 = new Resulltado();
        r1.setIdResultado(1);
        r2.setIdResultado(2);
        assertFalse(r1.equals(r2));
    }
    @Test
    public void testHashCode() {
        Resulltado r = new Resulltado();
        r.setIdResultado(5);
        int expected = 5;
        assertEquals(expected, r.hashCode());
    }
    @Test
    public void testToString() {
        Resulltado r = new Resulltado();
        r.setIdResultado(7);
        String result = r.toString();
        assertTrue(result.contains("idResultado=7"));
    }
}