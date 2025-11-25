package com.web.proyectof.entidades;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class RolTest {
    @Test
    public void testConstructorVacio() {
        Rol rol = new Rol();
        assertNull(rol.getIdRol());
        assertNull(rol.getNombreRol());
        assertNull(rol.getHistorialCambio());
    }
    @Test
    public void testConstructorConParametros() {
        Rol rol = new Rol(1, "Admin", "Creación");
        assertEquals(Integer.valueOf(1), rol.getIdRol());
        assertEquals("Admin", rol.getNombreRol());
        assertEquals("Creación", rol.getHistorialCambio());
    }
    @Test
    public void testSettersYGetters() {
        Rol rol = new Rol();
        rol.setIdRol(10);
        rol.setNombreRol("Usuario");
        rol.setHistorialCambio("Actualización");
        assertEquals(Integer.valueOf(10), rol.getIdRol());
        assertEquals("Usuario", rol.getNombreRol());
        assertEquals("Actualización", rol.getHistorialCambio());
    }
    @Test
    public void testEqualsIguales() {
        Rol r1 = new Rol(1);
        Rol r2 = new Rol(1);
        assertTrue(r1.equals(r2));
        assertTrue(r2.equals(r1));
        assertEquals(r1.hashCode(), r2.hashCode());
    }
    @Test
    public void testEqualsDiferentes() {
        Rol r1 = new Rol(1);
        Rol r2 = new Rol(2);
        assertFalse(r1.equals(r2));
    }
    @Test
    public void testEqualsConIdNull() {
        Rol r1 = new Rol();
        Rol r2 = new Rol(1);
        assertFalse(r1.equals(r2));
        assertFalse(r2.equals(r1));
    }
    @Test
    public void testToString() {
        Rol rol = new Rol(5);
        String esperado = "com.web.proyectof.entidades.Rol[ idRol=5 ]";
        assertEquals(esperado, rol.toString());
    }
}