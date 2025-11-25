package com.web.proyectof.entidades;
import java.util.Arrays;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class AprobacionesTest {
    @Test
    public void testConstructorConParametros() {
        Date fechaProceso = new Date();
        Date fechaSolicitud = new Date();
        byte[] adjunto = new byte[]{1, 2, 3};
        Aprobaciones apr = new Aprobaciones(
                1,
                100,
                "REVISION",
                "ACTIVO",
                "Ninguno",
                fechaProceso,
                50,
                fechaSolicitud,
                999,
                adjunto
        );
        assertEquals(Integer.valueOf(1), apr.getIdAprobaciones());
        assertEquals(100, apr.getIdAdministrador());
        assertEquals("REVISION", apr.getTipoAprobacion());
        assertEquals("ACTIVO", apr.getEstado());
        assertEquals("Ninguno", apr.getMotivoRechazo());
        assertEquals(fechaProceso, apr.getFechaProceso());
        assertEquals(50, apr.getRolIdUsuarioPaciente());
        assertEquals(fechaSolicitud, apr.getFechaSolicitud());
        assertEquals(999, apr.getIdAprobacion());
        assertTrue(Arrays.equals(adjunto, apr.getDocumentoAdjunto()));
    }
    @Test
    public void testSettersYGetters() {
        Aprobaciones apr = new Aprobaciones();
        Date fechaProceso = new Date();
        Date fechaSolicitud = new Date();
        byte[] adjunto = new byte[]{9, 8, 7};
        apr.setIdAprobaciones(10);
        apr.setIdAdministrador(200);
        apr.setTipoAprobacion("APROBADO");
        apr.setEstado("VALIDO");
        apr.setMotivoRechazo("OK");
        apr.setFechaProceso(fechaProceso);
        apr.setRolIdUsuarioPaciente(77);
        apr.setFechaSolicitud(fechaSolicitud);
        apr.setIdAprobacion(500);
        apr.setDocumentoAdjunto(adjunto);
        assertEquals(Integer.valueOf(10), apr.getIdAprobaciones());
        assertEquals(200, apr.getIdAdministrador());
        assertEquals("APROBADO", apr.getTipoAprobacion());
        assertEquals("VALIDO", apr.getEstado());
        assertEquals("OK", apr.getMotivoRechazo());
        assertEquals(fechaProceso, apr.getFechaProceso());
        assertEquals(77, apr.getRolIdUsuarioPaciente());
        assertEquals(fechaSolicitud, apr.getFechaSolicitud());
        assertEquals(500, apr.getIdAprobacion());
        assertTrue(Arrays.equals(adjunto, apr.getDocumentoAdjunto()));
    }
    @Test
    public void testEqualsYHashCode() {
        Aprobaciones a1 = new Aprobaciones(1);
        Aprobaciones a2 = new Aprobaciones(1);
        Aprobaciones a3 = new Aprobaciones(2);
        assertTrue(a1.equals(a2));
        assertEquals(a1.hashCode(), a2.hashCode());
        assertFalse(a1.equals(a3));
        assertNotEquals(a1.hashCode(), a3.hashCode());
    }
    @Test
    public void testToString() {
        Aprobaciones apr = new Aprobaciones(7);
        String texto = apr.toString();
        assertNotNull(texto);
        assertTrue(texto.contains("idAprobaciones=7"));
    }
}