package zoo;

public class Bird extends Animal {
    public Bird() {
        super(111113, "Tweety", 5, 40);
        this.addAbility("fly");
    }

    @Override
    public String sound() {
        return "Piu";
    }
}
