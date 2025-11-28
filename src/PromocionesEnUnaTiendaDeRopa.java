import java.util.Scanner;

public class PromocionesEnUnaTiendaDeRopa {
    public static void ofrecerPrecios(){

        System.out.println("\n---------4.Promociones en una Tienda de Ropa---------");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el tipo de prenda (camisa, pantalon, chaqueta): ");
        String prenda = scanner.next();
        prenda = prenda.toLowerCase();


        System.out.print("Ingrese la cantidad a comprar: ");
        int cantidad = scanner.nextInt();

        int precio = 0;


        switch (prenda) {
            case "camisa":
                precio = 63000;
                break;
            case "pantalon":
                precio = 198000;
                break;
            case "chaqueta":
                precio = 670000;
                break;
            default:
                System.out.println("Invalido.");
                return;
        }

        double total = precio * cantidad;

        if (cantidad > 5) {
            total -= total * 0.15;
        }

        System.out.println("El total final a pagar es: $" + total);


    }
}
