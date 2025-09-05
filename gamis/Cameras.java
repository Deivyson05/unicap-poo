public class Cameras {
    public static int[] salas = {0, 1, 2, 3, 4, 5};

    public static void update() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
        for (int i = 0; i < salas.length; i++) {
            System.out.print("Sala " + i + " : ");

            for (int j = 0; j < Gayme.entidades.length; j++) {
                if (Gayme.entidades[j].position == salas[i]) {
                    System.out.println(Gayme.entidades[j].name);
                }
                
            }
            
        }
        System.out.println("");
    }
}