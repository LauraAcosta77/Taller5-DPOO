package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest
{
    private Combo combo;

    @BeforeEach
    void setup()
    {
        ArrayList<ProductoMenu> items = new ArrayList<>();

        items.add(new ProductoMenu("Corral", 14000));
        items.add(new ProductoMenu("Papas", 5000));

        combo = new Combo("Combo Corral", 0.1, items);
    }

    @Test
    void testGetNombre()
    {
        assertEquals("Combo Corral", combo.getNombre());
    }

    @Test
    void testGetPrecio()
    {
        assertEquals(17100, combo.getPrecio());
    }

    @Test
    void testGenerarTextoFactura()
    {
        String texto = combo.generarTextoFactura();

        assertTrue(texto.contains("Combo Corral"));
    }
}