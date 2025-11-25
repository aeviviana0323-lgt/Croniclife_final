package com.web.proyectof.entidades;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class SedesTest {
    @Test
    public void testConstructorVacio() {
        Sedes sede = new Sedes();
        assertNull(sede.getIdSede());
        assertNull(sede.getNombreSede());
        assertNull(sede.getDireccionSede());
        assertNull(sede.getTelefonoSede());
        assertNull(sede.getCorreoSede());
    }
    @Test
    public void testConstructorConParametros() {
        Sedes sede = new Sedes(1, "Principal", "Calle 10 #20-30", "3001234567", "correo@empresa.com");
        assertEquals(Integer.valueOf(1), sede.getIdSede());
        assertEquals("Principal", sede.getNombreSede());
        assertEquals("Calle 10 #20-30", sede.getDireccionSede());
        assertEquals("3001234567", sede.getTelefonoSede());
        assertEquals("correo@empresa.com", sede.getCorreoSede());
    }
    @Test
    public void testSettersYGetters() {
        Sedes sede = new Sedes();
        sede.setIdSede(5);
        sede.setNombreSede("Sucursal Norte");
        sede.setDireccionSede("Avenida 5 #40-22");
        sede.setTelefonoSede("3179876543");
        sede.setCorreoSede("norte@empresa.com");
        assertEquals(Integer.valueOf(5), sede.getIdSede());
        assertEquals("Sucursal Norte", sede.getNombreSede());
        assertEquals("Avenida 5 #40-22", sede.getDireccionSede());
        assertEquals("3179876543", sede.getTelefonoSede());
        assertEquals("norte@empresa.com", sede.getCorreoSede());
    }
    @Test
    public void testEqualsIguales() {
        Sedes s1 = new Sedes(1);
        Sedes s2 = new Sedes(1);
        assertTrue(s1.equals(s2));
        assertTrue(s2.equals(s1));
        assertEquals(s1.hashCode(), s2.hashCode());
    }
    @Test
    public void testEqualsDiferentes() {
        Sedes s1 = new Sedes(1);
        Sedes s2 = new Sedes(2);
        assertFalse(s1.equals(s2));
    }
    @Test
    public void testEqualsConIdNull() {
        Sedes s1 = new Sedes();
        Sedes s2 = new Sedes(1);
        assertFalse(s1.equals(s2));
        assertFalse(s2.equals(s1));
    }
    @Test
    public void testToString() {
        Sedes sede = new Sedes(10);
        String esperado = "com.web.proyectof.entidades.Sedes[ idSede=10 ]";
        assertEquals(esperado, sede.toString());
    }
}