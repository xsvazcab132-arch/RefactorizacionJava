package original;

/**
 * Clase que representa un pedido de un cliente.
 * Contiene información básica como nombre, dirección, producto,
 * cantidad, precio y estado de envío.
 * 
 * @author Sergio
 * @version 1.0
 */
public class pedido {

    /** Nombre del cliente */
    public String n;

    /** Dirección del cliente */
    public String d;

    /** Producto solicitado */
    public String p;

    /** Cantidad de productos */
    public int c;

    /** Precio unitario del producto */
    public double pr;

    /** Indica si el pedido ha sido enviado */
    public boolean e;

    /**
     * Constructor de la clase pedido.
     * 
     * @param n Nombre del cliente
     * @param d Dirección del cliente
     * @param p Producto solicitado
     * @param c Cantidad de productos
     * @param pr Precio unitario
     * @param e Estado del envío (true si está enviado)
     */
    public pedido(String n, String d, String p, int c, double pr, boolean e) {
        this.n = n;
        this.d = d;
        this.p = p;
        this.c = c;
        this.pr = pr;
        this.e = e;
    }

    /**
     * Muestra por pantalla los datos del pedido.
     */
    public void mostrar() {
        System.out.println("Cliente: " + n);
        System.out.println("Dirección: " + d);
        System.out.println("Producto: " + p);
        System.out.println("Cantidad: " + c);
        System.out.println("Precio: " + pr);
        System.out.println("Enviado: " + e);
    }

    /**
     * Calcula el total del pedido aplicando descuentos:
     * - 10% de descuento si la cantidad es mayor a 10
     * - Descuento adicional de 20€ si el total supera 200€
     * 
     * @return Total final del pedido
     */
    public double calc() {
        double t = c * pr;

        if (c > 10) {
            t = t - (t * 0.1);
        }

        if (t > 200) {
            t = t - 20;
        }

        return t;
    }

    /**
     * Procesa el pedido mostrando el total calculado
     * y el estado del envío.
     */
    public void proc() {
        double t = c * pr;

        if (c > 10) {
            t = t - (t * 0.1);
        }

        if (t > 200) {
            t = t - 20;
        }

        System.out.println("Total: " + t);

        if (e == false) {
            System.out.println("Pedido no enviado");
        } else {
            System.out.println("Pedido enviado");
        }
    }
}