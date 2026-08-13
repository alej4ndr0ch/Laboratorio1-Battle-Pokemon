public enum Type {
    FUEGO,
    PLANTA,
    AGUA,
    ELECTRICIDAD;

    public int calcularEfecto(Type enemigo) {

        if (this == FUEGO && enemigo == PLANTA)
            return 20;

        if (this == PLANTA && enemigo == AGUA)
            return 20;

        if (this == AGUA && enemigo == FUEGO)
            return 20;

        if (this == ELECTRICIDAD && enemigo == AGUA)
            return 20;

        if (this == FUEGO && enemigo == AGUA)
            return -10;

        if (this == PLANTA && enemigo == FUEGO)
            return -10;

        if (this == AGUA && enemigo == PLANTA)
            return -10;

        if (this == AGUA && enemigo == ELECTRICIDAD)
            return -10;

        return 0;
    }
}
