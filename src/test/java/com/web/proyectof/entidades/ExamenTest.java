package com.web.proyectof.entidades;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class ExamenTest {
    @Test
    public void testConstructorVacio() {
        Examen examen = new Examen();
        assertNotNull(examen);
    }
    @Test
    public void testConstructorConParametros() {
        Examen examen = new Examen(
                1,             // idExamen
                10,            // idPaciente
                "Hemograma",   // nombreExamen
                "Sangre",      // tipoExamen
                "Ayuno 8h",    // preparacion
                "Pendiente",   // estadoExamen
                "Revisión general" // descripcion
        );
        assertEquals((Integer) 1, examen.getIdExamen());
        assertEquals(10, examen.getIdPaciente());
        assertEquals("Hemograma", examen.getNombreExamen());
        assertEquals("Sangre", examen.getTipoExamen());
        assertEquals("Ayuno 8h", examen.getPreparacion());
        assertEquals("Pendiente", examen.getEstadoExamen());
        assertEquals("Revisión general", examen.getDescripcion());
    }
    @Test
    public void testGettersSetters() {
        Examen examen = new Examen();
        examen.setIdExamen(2);
        examen.setIdPaciente(20);
        examen.setNombreExamen("Resonancia");
        examen.setTipoExamen("Imagen");
        examen.setPreparacion("Sin metal");
        examen.setEstadoExamen("Completado");
        examen.setDescripcion("Estudio cerebral");
        assertEquals((Integer) 2, examen.getIdExamen());
        assertEquals(20, examen.getIdPaciente());
        assertEquals("Resonancia", examen.getNombreExamen());
        assertEquals("Imagen", examen.getTipoExamen());
        assertEquals("Sin metal", examen.getPreparacion());
        assertEquals("Completado", examen.getEstadoExamen());
        assertEquals("Estudio cerebral", examen.getDescripcion());
    }
    @Test
    public void testEquals() {
        Examen e1 = new Examen();
        Examen e2 = new Examen();
        e1.setIdExamen(1);
        e2.setIdExamen(1);
        assertTrue(e1.equals(e2));
        assertTrue(e2.equals(e1));
    }
    @Test
    public void testEqualsNotSame() {
        Examen e1 = new Examen();
        Examen e2 = new Examen();
        e1.setIdExamen(1);
        e2.setIdExamen(2);
        assertFalse(e1.equals(e2));
    }
    @Test
    public void testHashCode() {
        Examen e1 = new Examen();
        Examen e2 = new Examen();
        e1.setIdExamen(5);
        e2.setIdExamen(5);
        assertEquals(e1.hashCode(), e2.hashCode());
    }
    @Test
    public void testToString() {
        Examen examen = new Examen();
        examen.setIdExamen(50);
        String esperado = "com.web.proyectof.entidades.Examen[ idExamen=50 ]";
        assertEquals(esperado, examen.toString());
    }
}