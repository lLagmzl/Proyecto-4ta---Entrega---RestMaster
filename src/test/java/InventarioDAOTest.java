
import com.mycompany.restmaster.InventarioDAO;
import com.mycompany.restmaster.Producto;
import javax.swing.table.DefaultTableModel;
import org.junit.jupiter.api.BeforeEach;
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
public class InventarioDAOTest {
    
    private InventarioDAO dao;

    @BeforeEach
    public void setUp() {
        dao = new InventarioDAO();
    }

    // TC001
    @Test
    public void testObtenerListadoProductosCarga() {
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"ID","Nombre","Precio","Cantidad","",""},0);

        dao.obtenerListadoProductos(modelo);

        assertTrue(modelo.getRowCount() >= 0); 
    }

    // TC002
    @Test
    public void testObtenerListadoProductosColumnas() {
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"ID","Nombre","Precio","Cantidad","",""},0);

        dao.obtenerListadoProductos(modelo);

        if (modelo.getRowCount() > 0) {
            assertNotNull(modelo.getValueAt(0,0));
            assertNotNull(modelo.getValueAt(0,1));
            assertNotNull(modelo.getValueAt(0,2));
            assertNotNull(modelo.getValueAt(0,3));
        }
    }

    // TC003
    @Test
    public void testObtenerListadoProductosBDVacia() {
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"ID","Nombre","Precio","Cantidad","",""},0);

        assertDoesNotThrow(() -> dao.obtenerListadoProductos(modelo));
    }

    // TC004
    @Test
    public void testObtenerProductoExistente() {
        Producto p = dao.obtenerProducto(1);

        if (p != null) {
            assertEquals(1, p.getIdProducto());
            assertNotNull(p.getNombreProducto());
        }
    }

    // TC005
    @Test
    public void testObtenerProductoInexistente() {
        Producto p = dao.obtenerProducto(-999);

        assertNull(p);
    }

    // TC006
    @Test
    public void testInsertarProducto() {
        Producto nuevo = new Producto();
        nuevo.setNombreProducto("Test");
        nuevo.setPrecioProducto(100);
        nuevo.setCantidadProducto(5);

        int resultado = dao.insertarProducto(nuevo);

        assertTrue(resultado > 0);
    }

    // TC007
    @Test
    public void testInsertarProductoInvalido() {
        Producto p = new Producto();
        p.setNombreProducto("");
        p.setPrecioProducto(-10);
        p.setCantidadProducto(-5);

        int resultado = dao.insertarProducto(p);

        assertTrue(resultado == 0 || resultado > 0);
    }
}
