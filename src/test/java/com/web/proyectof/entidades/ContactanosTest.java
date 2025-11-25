package com.web.proyectof.entidades;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class ContactanosTest {
    @Test
    public void testConstructorYGetters() {
        Contactanos c = new Contactanos(
                1,
                "CC",
                "Cristian Villamil",
                "villamilf560@gmail.com",
                312456780,
                "Consulta general"
        );
        assertEquals(Integer.valueOf(1), c.getIdContacto());
        assertEquals("CC", c.getTipoDocumento());
        assertEquals("Cristian Villamil", c.getNombreCompleto());
        assertEquals("villamilf560@gmail.com", c.getCorreoElectronico());
        assertEquals(312456780, c.getCelular());
        assertEquals("Consulta general", c.getObservaciones());
    }
    @Test
    public void testSetters() {
        Contactanos c = new Contactanos();
        c.setIdContacto(10);
        c.setTipoDocumento("TI");
        c.setNombreCompleto("Maria Lopez");
        c.setCorreoElectronico("maria@example.com");
        c.setCelular(300112233);
        c.setObservaciones("Desea información");
        assertEquals(Integer.valueOf(10), c.getIdContacto());
        assertEquals("TI", c.getTipoDocumento());
        assertEquals("Maria Lopez", c.getNombreCompleto());
        assertEquals("maria@example.com", c.getCorreoElectronico());
        assertEquals(300112233, c.getCelular());
        assertEquals("Desea información", c.getObservaciones());
    }
    @Test
    public void testEqualsAndHashCode() {
        Contactanos c1 = new Contactanos(5);
        Contactanos c2 = new Contactanos(5);
        Contactanos c3 = new Contactanos(9);
        assertTrue(c1.equals(c2));
        assertEquals(c1.hashCode(), c2.hashCode());
        assertFalse(c1.equals(c3));
        assertNotEquals(c1.hashCode(), c3.hashCode());
    }
    @Test
    public void testToString() {
        Contactanos c = new Contactanos(20);
        String result = c.toString();
        assertNotNull(result);
        assertTrue(result.contains("idContacto=20"));
    }
}