import java.util.Scanner;

public class ClasificacionDeMascotas {
    public static void AsignarVeterinario() {

        System.out.println("\n----2.Asignar veterinario especializado según tipo de mascota");

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n¿Qué tipo de animal tienes? (perro, gato, ave u otro");
        String tipoDeAnimal = scanner.nextLine();

        System.out.println("\n¿Qué edad tiene tu animal?");
        int edadAnimal = scanner.nextInt();
        String veterinario = "";

        //--------------------------------------------------------------------------------------------------------

        switch (tipoDeAnimal.toLowerCase()) {
            case "perro":
                veterinario = "veterinario canino";
                break;
            case "gato":
                veterinario = "veterinario felino";
                break;
            case "ave":
                veterinario = "veterinario de animales exóticos";
                break;
            default:
                veterinario = "veterinario general";
                break;
        }

        System.out.println("→ El veterinario de tu mascota será: " + veterinario);

        //------------------------------------------------------------------------------------------------------

        if ((tipoDeAnimal.equals("gato") || tipoDeAnimal.equals("perro")) && edadAnimal > 5){

            System.out.println("Tu mascota por recomendacion ya debe ser vacunado por ser mayor de 5 años");

        }

    }

}
