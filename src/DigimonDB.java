import java.util.ArrayList;
import java.util.List;

public class DigimonDB {

    private List<Digimon> digimons;
    private int puntos;

    public DigimonDB() {
        digimons = new ArrayList<>();
        puntos = 0;

        cargarDigimons();
    }

    private void cargarDigimons() {

        digimons.add(new Digimon(
            "Agumon", 50, 30, 100, Type.FUEGO
        ));

        digimons.add(new Digimon(
            "Palmon", 40, 40, 100, Type.PLANTA
        ));

        digimons.add(new Digimon(
            "Gomamon", 45, 35, 100, Type.AGUA
        ));

        digimons.add(new Digimon(
            "Tentomon", 55, 25, 100, Type.ELECTRICIDAD
        ));
    }

    public List<Digimon> getDigimons() {
        return digimons;
    }

    public int getPuntos() {
        return puntos;
    }
}
