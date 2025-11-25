package com.web.proyectof.entidades;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class SintomasHasPatologiaTest {
    @Test
    public void testConstructorVacio() {
        SintomasHasPatologia shp = new SintomasHasPatologia();
        assertNull(shp.getIdSintomaPatologia());
        assertEquals(0, shp.getSintomasIDSINTOMAS());
    }
    @Test
    public void testConstructorConId() {
        SintomasHasPatologia shp = new SintomasHasPatologia(10);
        assertEquals(Integer.valueOf(10), shp.getIdSintomaPatologia());
    }
    @Test
    public void testConstructorConParametros() {
        SintomasHasPatologia shp = new SintomasHasPatologia(5, 99);
        assertEquals(Integer.valueOf(5), shp.getIdSintomaPatologia());
        assertEquals(99, shp.getSintomasIDSINTOMAS());
    }
    @Test
    public void testSettersYGetters() {
        SintomasHasPatologia shp = new SintomasHasPatologia();
        shp.setIdSintomaPatologia(20);
        shp.setSintomasIDSINTOMAS(55);
        assertEquals(Integer.valueOf(20), shp.getIdSintomaPatologia());
        assertEquals(55, shp.getSintomasIDSINTOMAS());
    }
    @Test
    public void testEqualsIguales() {
        SintomasHasPatologia s1 = new SintomasHasPatologia(1);
        SintomasHasPatologia s2 = new SintomasHasPatologia(1);
        assertTrue(s1.equals(s2));
        assertTrue(s2.equals(s1));
        assertEquals(s1.hashCode(), s2.hashCode());
    }
    @Test
    public void testEqualsDiferentes() {
        SintomasHasPatologia s1 = new SintomasHasPatologia(1);
        SintomasHasPatologia s2 = new SintomasHasPatologia(2);
        assertFalse(s1.equals(s2));
    }
    @Test
    public void testEqualsConIdNull() {
        SintomasHasPatologia s1 = new SintomasHasPatologia();
        SintomasHasPatologia s2 = new SintomasHasPatologia(3);
        assertFalse(s1.equals(s2));
        assertFalse(s2.equals(s1));
    }
    @Test
    public void testToString() {
        SintomasHasPatologia shp = new SintomasHasPatologia(7);
        String esperado = "com.web.proyectof.entidades.SintomasHasPatologia[ idSintomaPatologia=7 ]";
        assertEquals(esperado, shp.toString());
    }
}