package zoo;

public class Cat extends Animal {
    public Cat() {
        super(111111, "Wiskers", 5, 40);
        this.addAbility("agility");
    }

    @Override
    public String sound() {
        return "Meow";
    }
}
