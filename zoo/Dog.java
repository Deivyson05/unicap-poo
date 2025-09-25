package zoo;

public class Dog extends Animal {
    public Dog() {
        super(111112, "Buddy", 6, 40);
        this.addAbility("sniff");
    }

    @Override
    public String sound() {
        return "Au";
    }
}
