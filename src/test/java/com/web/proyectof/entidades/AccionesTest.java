package com.web.proyectof.entidades;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class AccionesTest {
    @Test
    public void testConstructorYGetters() {
        Acciones accion = new Acciones(1, "RegistrarUsuario");
        assertEquals(Integer.valueOf(1), accion.getIdAccion());
        assertEquals("RegistrarUsuario", accion.getNombreAccion());
    }
    @Test
    public void testSetters() {
        Acciones accion = new Acciones();
        accion.setIdAccion(10);
        accion.setNombreAccion("EliminarProducto");
        assertEquals(Integer.valueOf(10), accion.getIdAccion());
        assertEquals("EliminarProducto", accion.getNombreAccion());
    }
    @Test
    public void testEqualsAndHashCode() {
        Acciones a1 = new Acciones(1, "AccionA");
        Acciones a2 = new Acciones(1, "AccionB"); // nombre distinto, pero id igual
        Acciones a3 = new Acciones(2, "AccionA");
        assertTrue(a1.equals(a2));
        assertEquals(a1.hashCode(), a2.hashCode());
        assertFalse(a1.equals(a3));
        assertNotEquals(a1.hashCode(), a3.hashCode());
    }
    @Test
    public void testToString() {
        Acciones accion = new Acciones(5, "Crear");
        String resultado = accion.toString();
        assertNotNull(resultado);
        assertTrue(resultado.contains("idAccion=5"));
    }
}