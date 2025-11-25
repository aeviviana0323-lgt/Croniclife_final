package com.web.proyectof.entidades;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class MedicamentosTest {
    private Medicamentos medicamento;
    @BeforeEach
    public void setUp() {
        medicamento = new Medicamentos();
    }
    @Test
    public void testSetAndGetId() {
        Integer id = 10;
        medicamento.setId(id);
        assertEquals(id, medicamento.getId());
    }
    @Test
    public void testSetAndGetMedicoTratante() {
        String medico = "Dr. Pérez";
        medicamento.setMedicoTratante(medico);
        assertEquals(medico, medicamento.getMedicoTratante());
    }
    @Test
    public void testSetAndGetNombreMedicamento() {
        String nombre = "Ibuprofeno";
        medicamento.setNombreMedicamento(nombre);
        assertEquals(nombre, medicamento.getNombreMedicamento());
    }
    @Test
    public void testSetAndGetDosificacion() {
        String dosis = "400mg";
        medicamento.setDosificacion(dosis);
        assertEquals(dosis, medicamento.getDosificacion());
    }
    @Test
    public void testSetAndGetDescripcion() {
        String descripcion = "Medicamento para dolor e inflamación";
        medicamento.setDescripcion(descripcion);
        assertEquals(descripcion, medicamento.getDescripcion());
    }
    @Test
    public void testSetAndGetLaboratorio() {
        String lab = "Genfar";
        medicamento.setLaboratorio(lab);
        assertEquals(lab, medicamento.getLaboratorio());
    }
    @Test
    public void testSetAndGetConcentracionMedicamento() {
        String conc = "400mg tableta";
        medicamento.setConcentracionMedicamento(conc);
        assertEquals(conc, medicamento.getConcentracionMedicamento());
    }
    @Test
    public void testSetAndGetRutaAdministracion() {
        String ruta = "Oral";
        medicamento.setRutaAdministracion(ruta);
        assertEquals(ruta, medicamento.getRutaAdministracion());
    }
    @Test
    public void testSetAndGetEstadoMedicamento() {
        String estado = "ACTIVO";
        medicamento.setEstadoMedicamento(estado);
        assertEquals(estado, medicamento.getEstadoMedicamento());
    }
    @Test
    public void testSetAndGetFechaVencimiento() {
        Date fecha = new Date();
        medicamento.setFechaVencimiento(fecha);
        assertEquals(fecha, medicamento.getFechaVencimiento());
    }
    @Test
    public void testSetAndGetCategoria() {
        String categoria = "Analgésico";
        medicamento.setCategoria(categoria);
        assertEquals(categoria, medicamento.getCategoria());
    }
    @Test
    public void testSetAndGetFechaFabricacion() {
        Date fecha = new Date();
        medicamento.setFechaFabricacion(fecha);
        assertEquals(fecha, medicamento.getFechaFabricacion());
    }
    @Test
    public void testSetAndGetNumeroLote() {
        String lote = "L12345";
        medicamento.setNumeroLote(lote);
        assertEquals(lote, medicamento.getNumeroLote());
    }
    @Test
    public void testSetAndGetFotoMedicamento() {
        byte[] foto = new byte[]{1, 2, 3};
        medicamento.setFotoMedicamento(foto);
        assertArrayEquals(foto, medicamento.getFotoMedicamento());
    }
    @Test
    public void testEqualsSameId() {
        Medicamentos m1 = new Medicamentos();
        m1.setId(1);
        Medicamentos m2 = new Medicamentos();
        m2.setId(1);
        assertTrue(m1.equals(m2));
    }
    @Test
    public void testEqualsDifferentId() {
        Medicamentos m1 = new Medicamentos();
        m1.setId(1);
        Medicamentos m2 = new Medicamentos();
        m2.setId(2);
        assertFalse(m1.equals(m2));
    }
    @Test
    public void testHashCodeNotNull() {
        medicamento.setId(50);
        assertNotNull(medicamento.hashCode());
    }
    @Test
    public void testToString() {
        medicamento.setId(5);
        String esperado = "com.web.proyectof.entidades.Medicamentos[ id=5 ]";
        assertEquals(esperado, medicamento.toString());
    }
}