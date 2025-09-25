import java.util.ArrayList;

package zoo;

public class Zoo {
    private ArrayList<Animal> animals;

    public Zoo() {
        animals = new ArrayList<>();
    }
    void addAnimal(Animal animal) {
        animals.add(animal);
    }

    ArrayList<Animal> listAnimals() {
        return animals;
    }

    boolean removeAnimal(long id) {
        
    }
}
