package com.web.proyectof.entidades;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class PatologiaTest {
    private Patologia patologia;
    @BeforeEach
    public void setUp() {
        patologia = new Patologia();
    }
    @Test
    public void testSetAndGetIdPatologia() {
        Integer id = 100;
        patologia.setIdPatologia(id);
        assertEquals(id, patologia.getIdPatologia());
    }
    @Test
    public void testSetAndGetNombrePatologia() {
        String nombre = "Diabetes Mellitus tipo 2";
        patologia.setNombrePatologia(nombre);
        assertEquals(nombre, patologia.getNombrePatologia());
    }
    @Test
    public void testSetAndGetFechaInicio() {
        Date fecha = new Date();
        patologia.setFechaInicio(fecha);
        assertEquals(fecha, patologia.getFechaInicio());
    }
    @Test
    public void testSetAndGetFechaFin() {
        Date fecha = new Date();
        patologia.setFechaFin(fecha);
        assertEquals(fecha, patologia.getFechaFin());
    }
    @Test
    public void testSetAndGetCitas() {
        String citas = "12";
        patologia.setCitas(citas);
        assertEquals(citas, patologia.getCitas());
    }
    @Test
    public void testEqualsSameId() {
        Patologia p1 = new Patologia();
        p1.setIdPatologia(1);
        Patologia p2 = new Patologia();
        p2.setIdPatologia(1);
        assertTrue(p1.equals(p2));
    }
    @Test
    public void testEqualsDifferentId() {
        Patologia p1 = new Patologia();
        p1.setIdPatologia(1);
        Patologia p2 = new Patologia();
        p2.setIdPatologia(2);
        assertFalse(p1.equals(p2));
    }
    @Test
    public void testHashCodeNotNull() {
        patologia.setIdPatologia(99);
        assertNotNull(patologia.hashCode());
    }
    @Test
    public void testToString() {
        patologia.setIdPatologia(10);
        String esperado = "com.web.proyectof.entidades.Patologia[ idPatologia=10 ]";
        assertEquals(esperado, patologia.toString());
    }
}