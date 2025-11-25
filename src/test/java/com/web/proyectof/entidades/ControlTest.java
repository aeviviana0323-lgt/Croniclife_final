package com.web.proyectof.entidades;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class ControlTest {
    @Test
    public void testConstructorVacio() {
        Control control = new Control();
        assertNotNull(control);
    }
    @Test
    public void testConstructorConParametros() {
        Date fechaControl = new Date();
        Date fechaInicio = new Date();
        Control control = new Control(
                1,               // idControl
                10,              // idPatologia
                fechaControl,
                "120",           // nivelGlucosa
                "5",             // cantidadInsulina
                "120/80",        // presionArterial
                "Normal",        // tiroides
                "Feliz",         // estadoAnimo
                fechaInicio,
                "2 horas",       // duracion
                "Dolor leve",    // descripcionSintoma
                "Alta"           // intensidadSintoma
        );
        assertEquals((Integer)1, control.getIdControl());
        assertEquals(10, control.getIdPatologia());
        assertEquals(fechaControl, control.getFechaControl());
        assertEquals("120", control.getNivelGlucosa());
        assertEquals("5", control.getCantidadInsulina());
        assertEquals("120/80", control.getPresionArterial());
        assertEquals("Normal", control.getTiroides());
        assertEquals("Feliz", control.getEstadoAnimo());
        assertEquals(fechaInicio, control.getFechaInicio());
        assertEquals("2 horas", control.getDuracion());
        assertEquals("Dolor leve", control.getDescripcionSintoma());
        assertEquals("Alta", control.getIntensidadSintoma());
    }
    @Test
    public void testGettersSetters() {
        Control control = new Control();
        Date fechaControl = new Date();
        Date fechaInicio = new Date();
        control.setIdControl(2);
        control.setIdPatologia(5);
        control.setFechaControl(fechaControl);
        control.setNivelGlucosa("130");
        control.setCantidadInsulina("4");
        control.setPresionArterial("110/70");
        control.setTiroides("Alta");
        control.setEstadoAnimo("Triste");
        control.setFechaInicio(fechaInicio);
        control.setDuracion("1 hora");
        control.setDescripcionSintoma("Náuseas");
        control.setIntensidadSintoma("Media");
        assertEquals((Integer)2, control.getIdControl());
        assertEquals(5, control.getIdPatologia());
        assertEquals(fechaControl, control.getFechaControl());
        assertEquals("130", control.getNivelGlucosa());
        assertEquals("4", control.getCantidadInsulina());
        assertEquals("110/70", control.getPresionArterial());
        assertEquals("Alta", control.getTiroides());
        assertEquals("Triste", control.getEstadoAnimo());
        assertEquals(fechaInicio, control.getFechaInicio());
        assertEquals("1 hora", control.getDuracion());
        assertEquals("Náuseas", control.getDescripcionSintoma());
        assertEquals("Media", control.getIntensidadSintoma());
    }
    @Test
    public void testEquals() {
        Control c1 = new Control();
        Control c2 = new Control();
        c1.setIdControl(1);
        c2.setIdControl(1);
        assertTrue(c1.equals(c2));
        assertTrue(c2.equals(c1));
    }
    @Test
    public void testEqualsNotSame() {
        Control c1 = new Control();
        Control c2 = new Control();
        c1.setIdControl(1);
        c2.setIdControl(2);
        assertFalse(c1.equals(c2));
    }
    @Test
    public void testHashCode() {
        Control c1 = new Control();
        c1.setIdControl(3);
        Control c2 = new Control();
        c2.setIdControl(3);
        assertEquals(c1.hashCode(), c2.hashCode());
    }
    @Test
    public void testToString() {
        Control control = new Control();
        control.setIdControl(50);
        String esperado = "com.web.proyectof.entidades.Control[ idControl=50 ]";
        assertEquals(esperado, control.toString());
    }
}