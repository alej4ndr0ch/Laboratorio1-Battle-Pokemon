
public class Digimon {
    private String name;
    private int attack;
    private int defense;
    private int life;
    private Type type;
    private Digievolucion digievolucion;

    public Digimon(){

    }

    public Digimon(String name, int attack, int defense, int life, Type type){
        this.name = name;
        this.attack = attack;
        this.defense = defense;
        this.life = life;
        this.type = type;
    }

    public String getName(){
        return name;
    }

    public int getAttack(){
        return attack;
    }

    public int getDefense(){
        return defense;
    }

    public int getLife(){
        return life;
    }

    public Type getType(){
        return type;
    }

    public Digievolucion getDigievolucion(){
        return digievolucion;
    }

    public void Danio(int danio) {

        life = life - danio;

        if (life < 0) {
            life = 0;
        }
    }
}
