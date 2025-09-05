public class Gayme {
    public static Entidade[] entidades = new Entidade[4];
    public static void main(String args[]) {
        
        start();

    }

    public static void start() {
        entidades[0] = new Entidade("Freddy", 10);
        entidades[1] = new Entidade("Bonnie", 10);
        entidades[2] = new Entidade("Chica", 10);
        entidades[3] = new Entidade("Foxy", 10);


    }
}