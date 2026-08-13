public class ControladorCombate {

    private int ronda;

    private Entrenaitor entrenador1;
    private Entrenaitor entrenador2;

    private DigimonDB digimonDB;

    public ControladorCombate() {

        ronda = 1;

        digimonDB = new DigimonDB();

        entrenador1 = new Entrenaitor("Entrenador 1");
        entrenador2 = new Entrenaitor("Entrenador 2");
    }

    public void registrarEntrenadores(String nombre1, String nombre2) {
        entrenador1 = new Entrenaitor(nombre1);
        entrenador2 = new Entrenaitor(nombre2);
    }

    public void mostrarDigimonsDisponibles() {

        for (Digimon digimon : digimonDB.getDigimons()) {

            System.out.println(
                digimon.getName() +
                " | Ataque: " + digimon.getAttack() +
                " | Defensa: " + digimon.getDefense() +
                " | Vida: " + digimon.getLife() +
                " | Tipo: " + digimon.getType()
            );
        }
    }

    public void loopCombate() {
        for(int ronda = 1; ronda <= 4; ronda++){
            Digimon digimon1 = entrenador1.getSelectedDigimon();
            Digimon digimon2 = entrenador2.getSelectedDigimon();

            while (digimon1.getLife() > 0 && digimon2.getLife() > 0) {

                System.out.println("\n--------------------");
                System.out.println("RONDA " + ronda);
                System.out.println("--------------------");


                // DIGIMON 1 ATACA

                int danio1 =
                    digimon1.getAttack() - digimon2.getDefense();

                if (danio1 < 1) {
                    danio1 = 1;
                }

                digimon2.Danio(danio1);

                System.out.println(
                    digimon1.getName()
                    + " ataca a "
                    + digimon2.getName()
                );

                System.out.println(
                    "Daño: " + danio1
                );

                System.out.println(
                    "Vida de " +
                    digimon2.getName() +
                    ": " +
                    digimon2.getLife()
                );


                // COMPROBAR SI MURIÓ

                if (digimon2.getLife() <= 0) {

                    System.out.println(
                        "\n" +
                        digimon2.getName() +
                        " ha sido derrotado."
                    );

                    System.out.println(
                        entrenador1.getName() +
                        " gana el combate!"
                    );

                    break;
                }


                // DIGIMON 2 ATACA

                int danio2 =
                    digimon2.getAttack() - digimon1.getDefense();

                if (danio2 < 1) {
                    danio2 = 1;
                }

                digimon1.Danio(danio2);

                System.out.println(
                    "\n" +
                    digimon2.getName()
                    + " ataca a "
                    + digimon1.getName()
                );

                System.out.println(
                    "Daño: " + danio2
                );

                System.out.println(
                    "Vida de " +
                    digimon1.getName() +
                    ": " +
                    digimon1.getLife()
                );


                // COMPROBAR SI MURIÓ

                if (digimon1.getLife() <= 0) {

                    System.out.println(
                        "\n" +
                        digimon1.getName() +
                        " ha sido derrotado."
                    );

                    System.out.println(
                        entrenador2.getName() +
                        " gana el combate!"
                    );

                    break;
                }

                    ronda++;
                }
        }
        
    }

        public Entrenaitor getEntrenador1() {
            return entrenador1;
        }

        public Entrenaitor getEntrenador2() {
            return entrenador2;
        }

        public DigimonDB getDigimonDB() {
            return digimonDB;
        }

        public int getRonda() {
            return ronda;
        }
} 
