/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */
import Pantallas.RegistrarAsistencia;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AsistenciaPersonalTest {

    private RegistrarAsistencia registrar;

    @BeforeEach
    public void setUp() {
        registrar = new RegistrarAsistencia();
    }

    // TC001 - Registrar entrada correctamente
    @Test
    public void testRegistrarEntrada() {

        registrar.getTxtnombre().setText("glenda");
        registrar.getCmbHora().setSelectedItem("07:00");
        registrar.getCmbTurno().setSelectedItem("Matutino");
        registrar.getDateChooser().setDate(new Date());

        assertDoesNotThrow(() -> {
            registrar.registrarAsistencia("entrada");
        });
    }

    // TC002 - Registrar salida correctamente
    @Test
    public void testRegistrarSalida() {

        registrar.getTxtnombre().setText("dulce");
        registrar.getCmbHora().setSelectedItem("15:00");
        registrar.getCmbTurno().setSelectedItem("Vespertino");
        registrar.getDateChooser().setDate(new Date());

        assertDoesNotThrow(() -> {
            registrar.registrarAsistencia("salida");
        });
    }

    // TC003 - Registrar con campos vacios
    @Test
    public void testCamposVacios() {

        registrar.getTxtnombre().setText("");
        registrar.getCmbHora().setSelectedItem("Seleccione hora");
        registrar.getCmbTurno().setSelectedItem("Selecciona turno");
        registrar.getDateChooser().setDate(null);

        assertDoesNotThrow(() -> {
            registrar.registrarAsistencia("entrada");
        });
    }

    // TC004 - Usuario invalido
    @Test
    public void testUsuarioInvalido() {

        registrar.getTxtnombre().setText("juan");
        registrar.getCmbHora().setSelectedItem("07:00");
        registrar.getCmbTurno().setSelectedItem("Matutino");
        registrar.getDateChooser().setDate(new Date());

        assertDoesNotThrow(() -> {
            registrar.registrarAsistencia("entrada");
        });
    }

    // TC005 - Datos incompletos sin seleccionar hora y turno
    @Test
    public void testDatosIncompletos() {

        registrar.getTxtnombre().setText("glenda");
        registrar.getCmbHora().setSelectedItem("Seleccione hora");
        registrar.getCmbTurno().setSelectedItem("Selecciona turno");
        registrar.getDateChooser().setDate(new Date());

        assertDoesNotThrow(() -> {
            registrar.registrarAsistencia("entrada");
        });
    }

    // TC006 - Limpieza de campos despues del registro
    @Test
    public void testLimpiarCampos() {

        registrar.getTxtnombre().setText("glenda");
        registrar.getCmbHora().setSelectedItem("07:00");
        registrar.getCmbTurno().setSelectedItem("Matutino");
        registrar.getDateChooser().setDate(new Date());

        registrar.registrarAsistencia("entrada");

        assertEquals("", registrar.getTxtnombre().getText());
        assertEquals("Seleccione hora", registrar.getCmbHora().getSelectedItem());
        assertEquals("Selecciona turno", registrar.getCmbTurno().getSelectedItem());
        assertNull(registrar.getDateChooser().getDate());
    }
}
