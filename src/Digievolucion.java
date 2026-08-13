public class Digievolucion {

    private String name;
    private int efecto;
    private int probabilidad;

    public Digievolucion(String name, int efecto, int probabilidad) {
        this.name = name;
        this.efecto = efecto;
        this.probabilidad = probabilidad;
    }

    public String getName() {
        return name;
    }

    public int getEfecto() {
        return efecto;
    }

    public int getProbabilidad() {
        return probabilidad;
    }
}