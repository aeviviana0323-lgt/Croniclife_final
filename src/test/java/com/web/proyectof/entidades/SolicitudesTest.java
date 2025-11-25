package com.web.proyectof.entidades;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class SolicitudesTest {
    private Solicitudes solicitud;
    private byte[] archivo;
    @BeforeEach
    public void setUp() {
        archivo = new byte[]{1, 2, 3};
        solicitud = new Solicitudes(
                1,
                "CC",
                123456,
                "Juan Pérez",
                "Calle 123",
                "A domicilio",
                "Bogotá",
                "Cundinamarca",
                "correo@example.com",
                "correo@example.com",
                "3001234567",
                "3001234567",
                archivo,
                "orden.pdf",
                true
        );
    }
    @Test
    public void testConstructorYGetters() {
        assertEquals(Integer.valueOf(1), solicitud.getIdSolicitud());
        assertEquals("CC", solicitud.getTipoDocumento());
        assertEquals(Integer.valueOf(123456), solicitud.getNumeroDocumento());
        assertEquals("Juan Pérez", solicitud.getNombreCompleto());
        assertEquals("Calle 123", solicitud.getDireccionResidencia());
        assertEquals("A domicilio", solicitud.getIndicaciones());
        assertEquals("Bogotá", solicitud.getCiudad());
        assertEquals("Cundinamarca", solicitud.getDepartamento());
        assertEquals("correo@example.com", solicitud.getCorreoElectronico());
        assertEquals("correo@example.com", solicitud.getConfirmacionCorreo());
        assertEquals("3001234567", solicitud.getCelular());
        assertEquals("3001234567", solicitud.getConfirmacionCelular());
        assertArrayEquals(archivo, solicitud.getCargarOrdenMedica());
        assertEquals("orden.pdf", solicitud.getOrdenMedica());
        assertTrue(solicitud.getConfirmaTerminos());
    }
    @Test
    public void testSetters() {
        solicitud.setTipoDocumento("TI");
        solicitud.setNumeroDocumento(987654);
        solicitud.setNombreCompleto("María López");
        solicitud.setDireccionResidencia("Carrera 45");
        solicitud.setIndicaciones("Urgencia");
        solicitud.setCiudad("Medellín");
        solicitud.setDepartamento("Antioquia");
        solicitud.setCorreoElectronico("nuevo@example.com");
        solicitud.setConfirmacionCorreo("nuevo@example.com");
        solicitud.setCelular("3110000000");
        solicitud.setConfirmacionCelular("3110000000");
        solicitud.setCargarOrdenMedica(new byte[]{9, 9});
        solicitud.setOrdenMedica("nuevaOrden.pdf");
        solicitud.setConfirmaTerminos(false);
        assertEquals("TI", solicitud.getTipoDocumento());
        assertEquals(Integer.valueOf(987654), solicitud.getNumeroDocumento());
        assertEquals("María López", solicitud.getNombreCompleto());
        assertEquals("Carrera 45", solicitud.getDireccionResidencia());
        assertEquals("Urgencia", solicitud.getIndicaciones());
        assertEquals("Medellín", solicitud.getCiudad());
        assertEquals("Antioquia", solicitud.getDepartamento());
        assertEquals("nuevo@example.com", solicitud.getCorreoElectronico());
        assertEquals("nuevo@example.com", solicitud.getConfirmacionCorreo());
        assertEquals("3110000000", solicitud.getCelular());
        assertEquals("3110000000", solicitud.getConfirmacionCelular());
        assertArrayEquals(new byte[]{9, 9}, solicitud.getCargarOrdenMedica());
        assertEquals("nuevaOrden.pdf", solicitud.getOrdenMedica());
        assertFalse(solicitud.getConfirmaTerminos());
    }
    @Test
    public void testEquals() {
        Solicitudes otra = new Solicitudes(1);
        assertTrue(solicitud.equals(otra));
        Solicitudes diferente = new Solicitudes(99);
        assertFalse(solicitud.equals(diferente));
    }
    @Test
    public void testHashCode() {
        Solicitudes otra = new Solicitudes(1);
        assertEquals(solicitud.hashCode(), otra.hashCode());
    }
    @Test
    public void testToString() {
        String esperado = "com.web.proyectof.entidades.Solicitudes[ idSolicitud=1 ]";
        assertEquals(esperado, solicitud.toString());
    }
}