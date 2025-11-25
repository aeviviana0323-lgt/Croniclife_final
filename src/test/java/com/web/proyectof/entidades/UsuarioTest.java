package com.web.proyectof.entidades;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class UsuarioTest {
    @Test
    public void testSetAndGetId() {
        Usuario u = new Usuario();
        u.setId(10);
        assertEquals(Integer.valueOf(10), u.getId());
    }
    @Test
    public void testSetAndGetTipoDocumento() {
        Usuario u = new Usuario();
        u.setTipoDocumento("CC");
        assertEquals("CC", u.getTipoDocumento());
    }
    @Test
    public void testSetAndGetNumeroDocumento() {
        Usuario u = new Usuario();
        u.setNumeroDocumento("123456789");
        assertEquals("123456789", u.getNumeroDocumento());
    }
    @Test
    public void testSetAndGetPrimerNombre() {
        Usuario u = new Usuario();
        u.setPrimerNombre("Carlos");
        assertEquals("Carlos", u.getPrimerNombre());
    }
    @Test
    public void testSetAndGetSegundoNombre() {
        Usuario u = new Usuario();
        u.setSegundoNombre("Andrés");
        assertEquals("Andrés", u.getSegundoNombre());
    }
    @Test
    public void testSetAndGetPrimerApellido() {
        Usuario u = new Usuario();
        u.setPrimerApellido("Pérez");
        assertEquals("Pérez", u.getPrimerApellido());
    }
    @Test
    public void testSetAndGetSegundoApellido() {
        Usuario u = new Usuario();
        u.setSegundoApellido("Lopez");
        assertEquals("Lopez", u.getSegundoApellido());
    }
    @Test
    public void testSetAndGetTelUsuario() {
        Usuario u = new Usuario();
        u.setTelUsuario("3201234567");
        assertEquals("3201234567", u.getTelUsuario());
    }
    @Test
    public void testSetAndGetCorreoUsuario() {
        Usuario u = new Usuario();
        u.setCorreoUsuario("correo@mail.com");
        assertEquals("correo@mail.com", u.getCorreoUsuario());
    }
    @Test
    public void testSetAndGetCorreoConfirmado() {
        Usuario u = new Usuario();
        u.setCorreoConfirmado("correo@mail.com");
        assertEquals("correo@mail.com", u.getCorreoConfirmado());
    }
    @Test
    public void testSetAndGetPasswordUsuario() {
        Usuario u = new Usuario();
        u.setPasswordUsuario("123456");
        assertEquals("123456", u.getPasswordUsuario());
    }
    @Test
    public void testSetAndGetPasswordConfirmado() {
        Usuario u = new Usuario();
        u.setPasswordConfirmado("123456");
        assertEquals("123456", u.getPasswordConfirmado());
    }
    @Test
    public void testSetAndGetTipoUsuario() {
        Usuario u = new Usuario();
        u.setTipoUsuario("ADMIN");
        assertEquals("ADMIN", u.getTipoUsuario());
    }
    @Test
    public void testSetAndGetDireccionUsuario() {
        Usuario u = new Usuario();
        u.setDireccionUsuario("Calle 123");
        assertEquals("Calle 123", u.getDireccionUsuario());
    }
    @Test
    public void testSetAndGetEstadoUsuario() {
        Usuario u = new Usuario();
        u.setEstadoUsuario("Activo");
        assertEquals("Activo", u.getEstadoUsuario());
    }
    @Test
    public void testSetAndGetTipoRh() {
        Usuario u = new Usuario();
        u.setTipoRh("O+");
        assertEquals("O+", u.getTipoRh());
    }
    @Test
    public void testSetAndGetFechaNacimiento() {
        Usuario u = new Usuario();
        Date fecha = new Date();
        u.setFechaNacimiento(fecha);
        assertEquals(fecha, u.getFechaNacimiento());
    }
    @Test
    public void testSetAndGetGenero() {
        Usuario u = new Usuario();
        u.setGenero("MASCULINO");
        assertEquals("MASCULINO", u.getGenero());
    }
    @Test
    public void testSetAndGetFechaExpedicion() {
        Usuario u = new Usuario();
        Date fecha = new Date();
        u.setFechaExpedicion(fecha);
        assertEquals(fecha, u.getFechaExpedicion());
    }
    @Test
    public void testSetAndGetCiudadResidencia() {
        Usuario u = new Usuario();
        u.setCiudadResidencia("Bogotá");
        assertEquals("Bogotá", u.getCiudadResidencia());
    }
    @Test
    public void testSetAndGetDepartamentoResidencia() {
        Usuario u = new Usuario();
        u.setDepartamentoResidencia("Cundinamarca");
        assertEquals("Cundinamarca", u.getDepartamentoResidencia());
    }
    @Test
    public void testSetAndGetNombreCompleto() {
        Usuario u = new Usuario();
        u.setNombreCompleto("Carlos Pérez");
        assertEquals("Carlos Pérez", u.getNombreCompleto());
    }
    // ---------------------------
    // TEST EQUALS / HASHCODE
    // ---------------------------
    @Test
    public void testEqualsSameId() {
        Usuario u1 = new Usuario(1);
        Usuario u2 = new Usuario(1);
        assertTrue(u1.equals(u2));
    }
    @Test
    public void testEqualsDifferentId() {
        Usuario u1 = new Usuario(1);
        Usuario u2 = new Usuario(2);
        assertFalse(u1.equals(u2));
    }
    @Test
    public void testHashCode() {
        Usuario u = new Usuario(5);
        assertEquals(5, u.hashCode());
    }
    @Test
    public void testToString() {
        Usuario u = new Usuario(10);
        assertEquals("com.web.proyectof.entidades.Usuario[ id=10 ]", u.toString());
    }
}