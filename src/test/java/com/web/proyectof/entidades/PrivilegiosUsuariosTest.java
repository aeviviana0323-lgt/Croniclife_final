package com.web.proyectof.entidades;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class PrivilegiosUsuariosTest {
    @Test
    public void testSetAndGetIdPrivilegioUsuario() {
        PrivilegiosUsuarios p = new PrivilegiosUsuarios();
        p.setIdPrivilegioUsuario(10);
        assertEquals(Integer.valueOf(10), p.getIdPrivilegioUsuario());
    }
    @Test
    public void testSetAndGetFechaAsignacion() {
        PrivilegiosUsuarios p = new PrivilegiosUsuarios();
        Date fecha = new Date();
        p.setFechaAsignacion(fecha);
        assertEquals(fecha, p.getFechaAsignacion());
    }
    @Test
    public void testEquals() {
        PrivilegiosUsuarios p1 = new PrivilegiosUsuarios();
        PrivilegiosUsuarios p2 = new PrivilegiosUsuarios();
        p1.setIdPrivilegioUsuario(1);
        p2.setIdPrivilegioUsuario(1);
        assertTrue(p1.equals(p2));
    }
    @Test
    public void testNotEquals() {
        PrivilegiosUsuarios p1 = new PrivilegiosUsuarios();
        PrivilegiosUsuarios p2 = new PrivilegiosUsuarios();
        p1.setIdPrivilegioUsuario(1);
        p2.setIdPrivilegioUsuario(2);
        assertFalse(p1.equals(p2));
    }
    @Test
    public void testHashCode() {
        PrivilegiosUsuarios p = new PrivilegiosUsuarios();
        p.setIdPrivilegioUsuario(5);
        int expected = 5;
        assertEquals(expected, p.hashCode());
    }
    @Test
    public void testToString() {
        PrivilegiosUsuarios p = new PrivilegiosUsuarios();
        p.setIdPrivilegioUsuario(7);
        String result = p.toString();
        assertTrue(result.contains("idPrivilegioUsuario=7"));
    }
}