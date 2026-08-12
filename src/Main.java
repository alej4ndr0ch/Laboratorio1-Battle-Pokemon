import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ControladorCombate controlador = new ControladorCombate();

        System.out.print("Nombre del entrenador 1: ");
        String nombre1 = scanner.nextLine();

        System.out.print("Nombre del entrenador 2: ");
        String nombre2 = scanner.nextLine();

        controlador.registrarEntrenadores(nombre1, nombre2);

        System.out.println("\n--- DIGIMON DISPONIBLES ---");

        controlador.mostrarDigimonsDisponibles();

        System.out.println(
            "\n" + nombre1 + ", selecciona un Digimon:"
        );

        int opcion1 = scanner.nextInt();

        Digimon digimon1 = controlador
                .getDigimonDB()
                .getDigimons()
                .get(opcion1 - 1);

        controlador
                .getEntrenador1()
                .addDigimon(digimon1);

        controlador
                .getEntrenador1()
                .setSelectedDigimon(digimon1);

        System.out.println(
            "\n" + nombre2 + ", selecciona un Digimon:"
        );

        int opcion2 = scanner.nextInt();

        Digimon digimon2 = controlador
                .getDigimonDB()
                .getDigimons()
                .get(opcion2 - 1);

        controlador
                .getEntrenador2()
                .addDigimon(digimon2);

        controlador
                .getEntrenador2()
                .setSelectedDigimon(digimon2);

        System.out.println("\n====================");
        System.out.println("     COMBATE");
        System.out.println("====================");

        System.out.println(
            nombre1 + " utiliza a " + digimon1.getName()
        );

        System.out.println(
            nombre2 + " utiliza a " + digimon2.getName()
        );


        controlador.loopCombate();

        scanner.close();
    }
}