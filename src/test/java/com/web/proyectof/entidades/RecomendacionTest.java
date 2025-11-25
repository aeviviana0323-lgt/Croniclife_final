package com.web.proyectof.entidades;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class RecomendacionTest {
    @Test
    public void testSetAndGetIdRecomendacion() {
        Recomendacion r = new Recomendacion();
        r.setIdRecomendacion(5);
        assertEquals(Integer.valueOf(5), r.getIdRecomendacion());
    }
    @Test
    public void testSetAndGetIdPaciente() {
        Recomendacion r = new Recomendacion();
        r.setIdPaciente(20);
        assertEquals(20, r.getIdPaciente());
    }
    @Test
    public void testSetAndGetIdDoctor() {
        Recomendacion r = new Recomendacion();
        r.setIdDoctor(15);
        assertEquals(15, r.getIdDoctor());
    }
    @Test
    public void testSetAndGetFechaRecomendacion() {
        Recomendacion r = new Recomendacion();
        Date fecha = new Date();
        r.setFechaRecomendacion(fecha);
        assertEquals(fecha, r.getFechaRecomendacion());
    }
    @Test
    public void testSetAndGetDescripccionRecomendacion() {
        Recomendacion r = new Recomendacion();
        String desc = "Tomar agua cada 2 horas";
        r.setDescripccionRecomendacion(desc);
        assertEquals(desc, r.getDescripccionRecomendacion());
    }
    @Test
    public void testEquals() {
        Recomendacion r1 = new Recomendacion();
        Recomendacion r2 = new Recomendacion();
        r1.setIdRecomendacion(1);
        r2.setIdRecomendacion(1);
        assertTrue(r1.equals(r2));
    }
    @Test
    public void testNotEquals() {
        Recomendacion r1 = new Recomendacion();
        Recomendacion r2 = new Recomendacion();
        r1.setIdRecomendacion(1);
        r2.setIdRecomendacion(2);
        assertFalse(r1.equals(r2));
    }
    @Test
    public void testHashCode() {
        Recomendacion r = new Recomendacion();
        r.setIdRecomendacion(8);
        int expected = 8;
        assertEquals(expected, r.hashCode());
    }
    @Test
    public void testToString() {
        Recomendacion r = new Recomendacion();
        r.setIdRecomendacion(10);
        String result = r.toString();
        assertTrue(result.contains("idRecomendacion=10"));
    }
}