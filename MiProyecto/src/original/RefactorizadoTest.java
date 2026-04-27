package original;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Clase de pruebas unitarias para la clase Refactorizado.
 * Verifica el cálculo de totales y el estado del pedido.
 */
class RefactorizadoTest {

    /**
     * Caso 1: Sin descuentos
     */
    @Test
    void testSinDescuento() {
        Refactorizado p = new Refactorizado("Juan", "Sevilla", "Teclado", 2, 50, false);
        assertEquals(100, p.calcularTotal());
    }

    /**
     * Caso 2: Descuento por cantidad (>10)
     */
    @Test
    void testDescuentoCantidad() {
        Refactorizado p = new Refactorizado("Juan", "Sevilla", "Teclado", 12, 10, false);
        assertEquals(108, p.calcularTotal()); // 120 - 10%
    }

    /**
     * Caso 3: Descuento por total (>200€)
     */
    @Test
    void testDescuentoTotal() {
        Refactorizado p = new Refactorizado("Juan", "Sevilla", "Teclado", 5, 50, false);
        assertEquals(230, p.calcularTotal()); // 250 - 20
    }

    /**
     * Caso 4: Ambos descuentos
     */
    @Test
    void testAmbosDescuentos() {
        Refactorizado p = new Refactorizado("Juan", "Sevilla", "Teclado", 20, 15, false);
        assertEquals(250, p.calcularTotal());
    }

    /**
     * Caso 5: Estado no enviado
     */
    @Test
    void testPedidoNoEnviado() {
        Refactorizado p = new Refactorizado("Juan", "Sevilla", "Teclado", 2, 50, false);
        assertEquals("Pedido no enviado", p.obtenerEstadoEnvio());
    }

    /**
     * Caso 6: Estado enviado
     */
    @Test
    void testPedidoEnviado() {
        Refactorizado p = new Refactorizado("Juan", "Sevilla", "Teclado", 2, 50, true);
        assertEquals("Pedido enviado", p.obtenerEstadoEnvio());
    }

    /**
     * Caso 7: Caso límite (cantidad = 10, sin descuento por cantidad)
     */
    @Test
    void testCantidadLimite() {
        Refactorizado p = new Refactorizado("Juan", "Sevilla", "Teclado", 10, 10, false);
        assertEquals(100, p.calcularTotal());
    }

    /**
     * Caso 8: Caso límite (total = 200, sin descuento fijo)
     */
    @Test
    void testTotalLimite() {
        Refactorizado p = new Refactorizado("Juan", "Sevilla", "Teclado", 10, 20, false);
        assertEquals(200, p.calcularTotal());
    }
}