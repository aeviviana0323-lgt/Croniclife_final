package com.web.proyectof.entidades;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class SeguimientoTest {
    @Test
    public void testConstructorVacio() {
        Seguimiento seg = new Seguimiento();
        assertNull(seg.getIdSeguimiento());
        assertEquals(0, seg.getIdPatologia());
        assertEquals(0, seg.getIdPaciente());
        assertNull(seg.getInforme());
        assertNull(seg.getObservaciones());
    }
    @Test
    public void testConstructorConParametros() {
        byte[] informe = {1, 2, 3};
        Seguimiento seg = new Seguimiento(5, 10, 20, informe, "Observación inicial");
        assertEquals(Integer.valueOf(5), seg.getIdSeguimiento());
        assertEquals(10, seg.getIdPatologia());
        assertEquals(20, seg.getIdPaciente());
        assertArrayEquals(informe, seg.getInforme());
        assertEquals("Observación inicial", seg.getObservaciones());
    }
    @Test
    public void testSettersYGetters() {
        Seguimiento seg = new Seguimiento();
        byte[] informe = {9, 8, 7};
        seg.setIdSeguimiento(100);
        seg.setIdPatologia(50);
        seg.setIdPaciente(60);
        seg.setInforme(informe);
        seg.setObservaciones("Paciente estable");
        assertEquals(Integer.valueOf(100), seg.getIdSeguimiento());
        assertEquals(50, seg.getIdPatologia());
        assertEquals(60, seg.getIdPaciente());
        assertArrayEquals(informe, seg.getInforme());
        assertEquals("Paciente estable", seg.getObservaciones());
    }
    @Test
    public void testEqualsIguales() {
        Seguimiento s1 = new Seguimiento(1);
        Seguimiento s2 = new Seguimiento(1);
        assertTrue(s1.equals(s2));
        assertTrue(s2.equals(s1));
        assertEquals(s1.hashCode(), s2.hashCode());
    }
    @Test
    public void testEqualsDiferentes() {
        Seguimiento s1 = new Seguimiento(1);
        Seguimiento s2 = new Seguimiento(2);
        assertFalse(s1.equals(s2));
    }
    @Test
    public void testEqualsConIdNull() {
        Seguimiento s1 = new Seguimiento();
        Seguimiento s2 = new Seguimiento(1);
        assertFalse(s1.equals(s2));
        assertFalse(s2.equals(s1));
    }
    @Test
    public void testToString() {
        Seguimiento seg = new Seguimiento(7);
        String esperado = "com.web.proyectof.entidades.Seguimiento[ idSeguimiento=7 ]";
        assertEquals(esperado, seg.toString());
    }
}