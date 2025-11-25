package com.web.proyectof.entidades;
import java.util.Date;
import org.junit.jupiter.api.Test;
//import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
public class InicioSesionTest {
    @Test
    public void testConstructorYGetters() {
        Date fecha = new Date();
        InicioSesion inicio = new InicioSesion(1, "CC", 12345, "clave123", fecha);
        assertEquals(Integer.valueOf(1), inicio.getId());
        assertEquals("CC", inicio.getTipoDocumento());
        assertEquals(12345, inicio.getNumeroDocumento());
        assertEquals("clave123", inicio.getPasswordUsuario());
        assertEquals(fecha, inicio.getFechaIngreso());
    }
    @Test
    public void testSetters() {
        InicioSesion inicio = new InicioSesion();
        Date fecha = new Date();
        inicio.setId(10);
        inicio.setTipoDocumento("TI");
        inicio.setNumeroDocumento(98765);
        inicio.setPasswordUsuario("pass");
        inicio.setFechaIngreso(fecha);
        assertEquals(Integer.valueOf(10), inicio.getId());
        assertEquals("TI", inicio.getTipoDocumento());
        assertEquals(98765, inicio.getNumeroDocumento());
        assertEquals("pass", inicio.getPasswordUsuario());
        assertEquals(fecha, inicio.getFechaIngreso());
    }
    @Test
    public void testEqualsAndHashCode() {
        InicioSesion i1 = new InicioSesion(1);
        InicioSesion i2 = new InicioSesion(1);
        InicioSesion i3 = new InicioSesion(2);
        assertTrue(i1.equals(i2));
        assertEquals(i1.hashCode(), i2.hashCode());
        assertFalse(i1.equals(i3));
        assertNotEquals(i1.hashCode(), i3.hashCode());
    }
    @Test
    public void testToString() {
        InicioSesion inicio = new InicioSesion(5);
        String resultado = inicio.toString();
        assertNotNull(resultado);
        assertTrue(resultado.contains("id=5"));
    }
}