package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class PedidoTest
{
    private Pedido pedido;

    @BeforeEach
    void setup()
    {
        pedido = new Pedido("Laura", "Bogotá");
    }

    @Test
    void testAgregarProducto()
    {
        pedido.agregarProducto(new ProductoMenu("Corral", 14000));

        assertTrue(pedido.generarTextoFactura().contains("Corral"));
    }

    @Test
    void testPrecioTotal()
    {
        pedido.agregarProducto(new ProductoMenu("Corral", 10000));

        int total = pedido.getPrecioTotalPedido();

        assertEquals(11900, total);
    }

    @Test
    void testGenerarTextoFactura()
    {
        pedido.agregarProducto(new ProductoMenu("Corral", 10000));

        String texto = pedido.generarTextoFactura();

        assertTrue(texto.contains("Laura"));
        assertTrue(texto.contains("Bogotá"));
        assertTrue(texto.contains("Precio Total"));
    }

    @Test
    void testGuardarFactura() throws Exception
    {
        File archivo = new File("./factura_test.txt");

        pedido.agregarProducto(new ProductoMenu("Corral", 10000));

        pedido.guardarFactura(archivo);

        assertTrue(archivo.exists());

        archivo.delete();
    }
}