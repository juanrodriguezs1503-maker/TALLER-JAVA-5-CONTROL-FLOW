import java.util.Scanner;

public class sistemaDeFacturacionParaUnSupermercado {
    public static void AplicarDescuento(){

        System.out.println("\n----1. Ejercicio 1----");

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n¿Cúal es el valor total de tu compra?");
        double totalDeLaCompra = scanner.nextDouble();

        System.out.println("\n¿Cuántos productos compraste?");
        int cantidadDeProductos = scanner.nextInt();

        System.out.println("\n¿Tienes membresía?");
        boolean membresia = scanner.nextBoolean();

        double descuento = 0;

        //-----------------------------------------------------------------------------

        if (membresia){
            descuento += totalDeLaCompra * 0.10;
        }
        double totalMembresia = totalDeLaCompra - descuento;
        System.out.println("\nEl total de tu compra es: $" + totalMembresia);

        //------------------------------------------------------------------------------

        if (cantidadDeProductos > 10){
            descuento += totalDeLaCompra * 0.05;
        }
        double totalCanProductos = totalDeLaCompra - descuento;
        System.out.println("\nEl total de tu compra es: $" + totalCanProductos);
    }
}
