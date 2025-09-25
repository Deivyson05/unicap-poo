import java.util.ArrayList;

package zoo;

public class Animal {
    private long id;
    private String name;
    private int age;
    private double weight;
    private ArrayList<String> abilities;

    public Animal(long id, String name, int age, double weight){
        this.id = id;
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.abilities = new ArrayList<>();
    }

    public String sound() {
        return "Buuuu";
    }

    public String performAbility(String ability) {
        boolean has = false;
        for (String ab : abilities) {
            if(ability == ab) {
                has = true;
            }
        }

        if(has) {
            return this.name + " can " + ability; 
        } else {
            return this.name + " can't " + ability;
        }
    }

    public void addAbility(String a) {
        abilities.add(a);
    }
}
