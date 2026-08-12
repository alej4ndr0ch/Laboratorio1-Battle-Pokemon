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

    public void loopCombate(){
        Digimon digimon1 = entrenador1.getSelectedDigimon();
        Digimon digimon2 = entrenador2.getSelectedDigimon();
        
        ronda = 1;

        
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
