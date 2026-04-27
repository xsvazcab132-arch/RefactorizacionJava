package original;

public class Main {

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("PRUEBA 1");
        System.out.println("==============================================");

        pedido p1 = new pedido("Juan", "Sevilla", "Teclado", 12, 25.5, false);
        Refactorizado r1 = new Refactorizado("Juan", "Sevilla", "Teclado", 12, 25.5, false);

        probarComparacion(p1, r1, 255.4);

        System.out.println("\n==============================================");
        System.out.println("PRUEBA 2");
        System.out.println("==============================================");

        pedido p2 = new pedido("Ana", "Dos Hermanas", "Ratón", 2, 15.0, false);
        Refactorizado r2 = new Refactorizado("Ana", "Dos Hermanas", "Ratón", 2, 15.0, false);

        probarComparacion(p2, r2, 30.0);

        System.out.println("\n==============================================");
        System.out.println("PRUEBA 3");
        System.out.println("==============================================");

        pedido p3 = new pedido("Luis", "Madrid", "Monitor", 12, 25.0, true);
        Refactorizado r3 = new Refactorizado("Luis", "Madrid", "Monitor", 12, 25.0, true);

        probarComparacion(p3, r3, 250.0);
    }

    public static void probarComparacion(pedido original, Refactorizado refactor, double totalEsperado) {

        System.out.println("----- VERSIÓN ORIGINAL -----");
        original.mostrar();
        double totalOriginal = original.calc();
        System.out.println("Total esperado: " + totalEsperado);
        System.out.println("Total obtenido original: " + totalOriginal);
        original.proc();

        System.out.println();

        System.out.println("----- VERSIÓN REFACTORIZADA -----");
        refactor.mostrarPedido();
        double totalRefactorizado = refactor.calcularTotal();
        System.out.println("Total esperado: " + totalEsperado);
        System.out.println("Total obtenido refactorizado: " + totalRefactorizado);
        refactor.procesarPedido();

        System.out.println();

        if (totalOriginal == totalRefactorizado) {
            System.out.println("COMPARACIÓN: ambas versiones devuelven el mismo resultado.");
        } else {
            System.out.println("COMPARACIÓN: las versiones no coinciden.");
        }
    }
}
