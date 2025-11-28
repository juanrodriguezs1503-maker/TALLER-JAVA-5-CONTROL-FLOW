import java.util.Scanner;

public class controlDeParqueadero {
    public static void controlarElAcceso(){

        System.out.println("\n----3. Control de Acceso a un Parqueadero-----");

        Scanner scanner = new Scanner(System.in);


        System.out.print("Ingresa el tipo de vehículo: ");
        String tipoDeVehiculo = scanner.next();
        tipoDeVehiculo = tipoDeVehiculo.toLowerCase();


        System.out.print("Ingresa la hora de llegada: ");
        int hora = scanner.nextInt();

        int valorInicial = 0;

        //------------------------------------------------------------------------------------------------------------------

        switch (tipoDeVehiculo) {
            case "carro":
                valorInicial = 3250;
                break;
            case "moto":
                valorInicial = 2140;
                break;
            case "bicicleta":
                valorInicial = 1000;
                break;
            default:
                System.out.println("Tipo de vehículo no válido.");
                return;
        }

        double valorTotal = valorInicial;

        if (hora > 20) {
            valorTotal += valorInicial * 0.20;
        }

        System.out.println("El costo total es: $" + valorTotal);



    }

}
