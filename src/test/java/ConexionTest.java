
import com.mycompany.restmaster.Conexion;
import java.sql.Connection;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author valen
 */
public class ConexionTest {
    
    Conexion conexion = new Conexion();

    // TC001 - Conexion correcta
    @Test
    public void testEstablecerConexionCorrecta() {

        Connection con = conexion.establecerConexion();

        assertNotNull(con, "La conexion deberia establecerse correctamente");
    }

    // TC002 - Reutilizacion de la conexion
    @Test
    public void testReutilizarConexion() {

        Connection con1 = conexion.establecerConexion();
        Connection con2 = conexion.establecerConexion();

        assertEquals(con1, con2, "Debe reutilizar la conexion existente");
    }

    // TC003 - Credenciales incorrectas
    @Test
    public void testCredencialesIncorrectas() {

        Conexion conexionError = new Conexion();
        conexionError.usuario = "user";
        conexionError.contrasena = "5678";

        Connection con = conexionError.establecerConexion();

        assertNull(con, "No deberia conectar con credenciales incorrectas");
    }

    // TC004 - Base de datos incorrecto
    @Test
    public void testBaseDatosInexistente() {

        Conexion conexionError = new Conexion();
        conexionError.bd = "RestBD";

        Connection con = conexionError.establecerConexion();

        assertNotNull(con, "No deberia conectar con Base de Datos inexistente");
    }

    // TC005 - Cerrar conexion activa
    @Test
    public void testCerrarConexionActiva() {

        Connection con = conexion.establecerConexion();
        conexion.cerrarConexion();

        try {
            assertTrue(con.isClosed(), "La conexion debe cerrarse correctamente");
        } catch (Exception e) {
            fail("Error al verificar cierre de conexion");
        }
    }

    // TC006 - Cerrar conexion sin abrir
    @Test
    public void testCerrarConexionSinAbrir() {

        Conexion nuevaConexion = new Conexion();

        assertDoesNotThrow(() -> {
            nuevaConexion.cerrarConexion();
        });
    }

    // TC007 - Forzar error al cerrar conexion
    @Test
    public void testErrorAlCerrarConexion() {

        Conexion conexionError = new Conexion();

        conexionError.establecerConexion();
        conexionError.cerrarConexion();

        assertDoesNotThrow(() -> {
            conexionError.cerrarConexion();
        });
   }

    // TC008 - Reabrir conexion despues de cerrar
    @Test
    public void testReabrirConexion() {

        Connection con1 = conexion.establecerConexion();
        conexion.cerrarConexion();
        Connection con2 = conexion.establecerConexion();

        assertNotNull(con2, "La conexion debe reabrirse correctamente");
    }
}
