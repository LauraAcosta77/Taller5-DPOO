package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest
{
    private ProductoMenu producto;

    @BeforeEach
    void setup()
    {
        producto = new ProductoMenu("Corral", 14000);
    }

    @Test
    void testGetNombre()
    {
        assertEquals("Corral", producto.getNombre());
    }

    @Test
    void testGetPrecio()
    {
        assertEquals(14000, producto.getPrecio());
    }

    @Test
    void testGenerarTextoFactura()
    {
        String texto = producto.generarTextoFactura();

        assertTrue(texto.contains("Corral"));
        assertTrue(texto.contains("14000"));
    }
}