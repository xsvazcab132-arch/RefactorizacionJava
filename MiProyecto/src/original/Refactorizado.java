package original;

/**
 * Clase que representa un pedido de un cliente.
 * Contiene la información básica del pedido, permite mostrar sus datos,
 * calcular el total aplicando descuentos y consultar su estado de envío.
 *
 * @author Sergio
 * @version 2.0
 */
public class Refactorizado {

    /** Porcentaje de descuento aplicado cuando la cantidad supera el mínimo establecido. */
    private static final double DESCUENTO_POR_CANTIDAD = 0.10;

    /** Cantidad mínima para aplicar descuento por volumen. */
    private static final int CANTIDAD_MINIMA_DESCUENTO = 10;

    /** Descuento fijo aplicado cuando el total supera el importe establecido. */
    private static final double DESCUENTO_FIJO = 20.0;

    /** Importe mínimo para aplicar el descuento fijo. */
    private static final double IMPORTE_MINIMO_DESCUENTO_FIJO = 200.0;

    /** Nombre del cliente. */
    private String nombreCliente;

    /** Dirección del cliente. */
    private String direccion;

    /** Producto solicitado. */
    private String producto;

    /** Cantidad de productos solicitados. */
    private int cantidad;

    /** Precio unitario del producto. */
    private double precioUnitario;

    /** Indica si el pedido ha sido enviado. */
    private boolean enviado;

    /**
     * Constructor de la clase refactorizado.
     *
     * @param nombreCliente nombre del cliente
     * @param direccion dirección del cliente
     * @param producto producto solicitado
     * @param cantidad cantidad de productos
     * @param precioUnitario precio unitario del producto
     * @param enviado estado del envío del pedido
     */
    public Refactorizado(String nombreCliente, String direccion, String producto, int cantidad,
            double precioUnitario, boolean enviado) {
        this.nombreCliente = nombreCliente;
        this.direccion = direccion;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.enviado = enviado;
    }

    /**
     * Muestra por pantalla los datos principales del pedido.
     */
    public void mostrarPedido() {
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Dirección: " + direccion);
        System.out.println("Producto: " + producto);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: " + precioUnitario);
        System.out.println("Enviado: " + enviado);
    }

    /**
     * Calcula el subtotal del pedido sin aplicar descuentos.
     *
     * @return subtotal del pedido
     */
    private double calcularSubtotal() {
        return cantidad * precioUnitario;
    }

    /**
     * Aplica el descuento por cantidad al total recibido,
     * siempre que se supere la cantidad mínima establecida.
     *
     * @param total importe sobre el que aplicar el descuento
     * @return total con el descuento por cantidad aplicado, si corresponde
     */
    private double aplicarDescuentoPorCantidad(double total) {
        if (cantidad > CANTIDAD_MINIMA_DESCUENTO) {
            total -= total * DESCUENTO_POR_CANTIDAD;
        }
        return total;
    }

    /**
     * Aplica un descuento fijo al total recibido cuando este supera
     * el importe mínimo establecido.
     *
     * @param total importe sobre el que aplicar el descuento fijo
     * @return total con el descuento fijo aplicado, si corresponde
     */
    private double aplicarDescuentoFijo(double total) {
        if (total > IMPORTE_MINIMO_DESCUENTO_FIJO) {
            total -= DESCUENTO_FIJO;
        }
        return total;
    }

    /**
     * Calcula el total final del pedido aplicando los descuentos correspondientes.
     *
     * @return total final del pedido
     */
    public double calcularTotal() {
        double total = calcularSubtotal();
        total = aplicarDescuentoPorCantidad(total);
        total = aplicarDescuentoFijo(total);
        return total;
    }

    /**
     * Devuelve el estado del pedido en formato texto.
     *
     * @return mensaje indicando si el pedido ha sido enviado o no
     */
    public String obtenerEstadoEnvio() {
        if (!enviado) {
            return "Pedido no enviado";
        }
        return "Pedido enviado";
    }

    /**
     * Procesa el pedido mostrando por pantalla el total calculado
     * y el estado del envío.
     */
    public void procesarPedido() {
        System.out.println("Total: " + calcularTotal());
        System.out.println(obtenerEstadoEnvio());
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public boolean isEnviado() {
        return enviado;
    }

    public void setEnviado(boolean enviado) {
        this.enviado = enviado;
    }
}