package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;

public class RestauranteTest
{
    private Restaurante restaurante;

    @BeforeEach
    void setup() throws Exception
    {
        restaurante = new Restaurante();

        restaurante.cargarInformacionRestaurante(
                new File("./data/ingredientes.txt"),
                new File("./data/menu.txt"),
                new File("./data/combos.txt"));
    }

    @Test
    void testCargarInformacion()
    {
        assertFalse(restaurante.getIngredientes().isEmpty());
        assertFalse(restaurante.getMenuBase().isEmpty());
        assertFalse(restaurante.getMenuCombos().isEmpty());
    }

    @Test
    void testIniciarPedido() throws Exception
    {
        restaurante.iniciarPedido("Laura", "Bogotá");

        assertNotNull(restaurante.getPedidoEnCurso());
    }

    @Test
    void testYaHayPedido()
    {
        assertThrows(YaHayUnPedidoEnCursoException.class, () -> {

            restaurante.iniciarPedido("Laura", "Bogotá");

            restaurante.iniciarPedido("Juan", "Cali");
        });
    }

    @Test
    void testCerrarPedidoSinPedido()
    {
        assertThrows(NoHayPedidoEnCursoException.class, () -> {

            restaurante.cerrarYGuardarPedido();
        });
    }
    @Test
    void testCerrarYGuardarPedidoExitoso() throws Exception
    {
        Restaurante restaurante = new Restaurante();
        restaurante.iniciarPedido("Laura", "Bogota");
        restaurante.cerrarYGuardarPedido();
        assertNull(restaurante.getPedidoEnCurso());
    }
    @Test
    void testGetPedidosConPedidoGuardado() throws Exception
    {
        Restaurante restaurante = new Restaurante();
        restaurante.iniciarPedido("Laura", "Bogota");
        restaurante.cerrarYGuardarPedido();
        assertEquals(1, restaurante.getPedidos().size());
    }

}



