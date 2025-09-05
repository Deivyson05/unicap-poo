import java.util.Random;

public class Entidade {
    Random rand = new Random();
    String name, type;
    int position = 0;
    int dificult;

    public Entidade(String name, int dificult) {
        this.name = name;
        this.dificult = dificult;

        this.on();
    }

    public void on() {

        new Thread(() -> {
            while (true) {
                if (randomNumber() <= dificult) {
                    this.position = rand.nextInt(6);
                    Cameras.update();
                }
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
            }
        }).start();
    }

    public int randomNumber() {
        return rand.nextInt(20) + 1;
    }
}