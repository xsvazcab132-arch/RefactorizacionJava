package original;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== PRUEBA 1 =====");
        Pedido1 p1 = new Pedido1("Juan", "Sevilla", "Teclado", 12, 25.5, false);
        p1.mostrarPedido();
        p1.procesarPedido();

        System.out.println("\n===== PRUEBA 2 =====");
        Pedido1 p2 = new Pedido1("Ana", "Dos Hermanas", "Ratón", 2, 15.0, false);
        p2.mostrarPedido();
        p2.procesarPedido();

        System.out.println("\n===== PRUEBA 3 =====");
        Pedido1 p3 = new Pedido1("Luis", "Madrid", "Monitor", 12, 25.0, true);
        p3.mostrarPedido();
        p3.procesarPedido();
    }
}