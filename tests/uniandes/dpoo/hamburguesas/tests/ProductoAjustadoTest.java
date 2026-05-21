package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoAjustadoTest
{
    private ProductoAjustado producto;
    private Ingrediente queso;

    @BeforeEach
    void setup()
    {
        ProductoMenu base = new ProductoMenu("Corral", 14000);
        producto = new ProductoAjustado(base);
        queso = new Ingrediente("Queso", 2000);
    }

    @Test
    void testGetNombre()
    {
        assertEquals("Corral", producto.getNombre());
    }

    @Test
    void testGetPrecio()
    {
        producto.agregarIngrediente(queso);
        assertEquals(16000, producto.getPrecio());
    }

    @Test
    void testGenerarTextoFactura()
    {
        producto.agregarIngrediente(queso);
        String texto = producto.generarTextoFactura();
        assertTrue(texto.contains("Queso"));
    }
    @Test
    void testEliminarIngrediente()
    {
        ProductoMenu base = new ProductoMenu("Corral", 14000);
        ProductoAjustado ajustado = new ProductoAjustado(base);
        Ingrediente ingrediente = new Ingrediente("Tomate", 1000);
        ajustado.eliminarIngrediente(ingrediente);

        assertNotNull(ajustado);
    }
    @Test
    void testAgregarIngrediente()
    {
        ProductoMenu base = new ProductoMenu("Corral", 14000);
        ProductoAjustado ajustado = new ProductoAjustado(base);
        Ingrediente ingrediente = new Ingrediente("Queso", 2000);
        ajustado.agregarIngrediente(ingrediente);
        assertNotNull(ajustado);
    }
    @Test
    void testGenerarTextoFacturaConIngredienteEliminado()
    {
        ProductoMenu base = new ProductoMenu("Corral", 14000);
        ProductoAjustado ajustado = new ProductoAjustado(base);
        Ingrediente ingrediente = new Ingrediente("Tomate", 1000);
        ajustado.eliminarIngrediente(ingrediente);
        String factura = ajustado.generarTextoFactura();
        assertTrue(factura.contains("-Tomate"));
    }
}