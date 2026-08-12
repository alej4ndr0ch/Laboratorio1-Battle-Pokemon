import java.util.ArrayList;
import java.util.List;

public class Entrenaitor {

    private String name;
    private List<Digimon> digimons;
    private Digimon selectedDigimon;

    public Entrenaitor(String name) {
        this.name = name;
        digimons = new ArrayList<>();
        selectedDigimon = null;
    }

    public List<Digimon> getDigimons() {
        return digimons;
    }

    public String getName() {
        return name;
    }

    public Digimon getSelectedDigimon() {
        return selectedDigimon;
    }

    public void setSelectedDigimon(Digimon selectedDigimon) {
        if (digimons.contains(selectedDigimon)) {
            this.selectedDigimon = selectedDigimon;
        }
    }

    public void addDigimon(Digimon digimon) {
        if (digimons.size() < 4) {
            digimons.add(digimon);
        }
    }
}
