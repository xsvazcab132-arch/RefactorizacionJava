package original;

public class Pedido1 {

    public String nombreCliente;
    public String direccion;
    public String producto;
    public int cantidad;
    public double precioUnitario;
    public boolean enviado;

    public Pedido1(String nombreCliente, String direccion, String producto, int cantidad, double precioUnitario, boolean enviado) {
        this.nombreCliente = nombreCliente;
        this.direccion = direccion;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.enviado = enviado;
    }

    public void mostrarPedido() {
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Dirección: " + direccion);
        System.out.println("Producto: " + producto);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: " + precioUnitario);
        System.out.println("Enviado: " + enviado);
    }

    public double calcularTotal() {
        double total = cantidad * precioUnitario;

        if (cantidad > 10) {
            total = total - (total * 0.1);
        }

        if (total > 200) {
            total = total - 20;
        }

        return total;
    }

    public void procesarPedido() {
        if (enviado) {
            System.out.println("El pedido ya fue enviado");
        } else {
            if (cantidad <= 0) {
                System.out.println("Cantidad no válida");
            } else {
                if (precioUnitario <= 0) {
                    System.out.println("Precio no válido");
                } else {
                    System.out.println("Procesando pedido...");
                    System.out.println("Total: " + calcularTotal());
                    enviado = true;
                }
            }
        }
    }
}