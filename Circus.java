package BobsCircus;

import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;

    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
    }


    // Add building
    public void addBuilding (Building building) {
    	buildings.add(building);
    }
    
    // Display all buildings
    public String displayAllBuildings() {
        StringBuilder list = new StringBuilder();

        for (Building building : buildings) {
            list.append(building).append("\n");
        }
        System.out.print(list.toString());
        return list.toString();
    }
    
    // Add person
    public void addPerson(Person person) {
    	persons.add(person);
    }
    
    // Display all persons
    public String displayAllPersons() {
        StringBuilder list = new StringBuilder();

        for (Person person : persons) {
            list.append(person).append("\n");
        }
        System.out.print(list.toString());
        return list.toString();
    }

    // Add animal
    public void addAnimal (Animal animal) {
    	animals.add(animal);
    }

    // Display all animals
    public String displayAllAnimals() {
        StringBuilder list = new StringBuilder();

        for (Animal animal : animals) {
            System.out.println(animal);
            animal.makeSound();
            animal.move();

            list.append(animal).append("\n");
        }

        return list.toString();
    }

    // Selection sort to sort animals by age
    public void sortAnimalsByAge () {
    	int totalAnimals = animals.size();
    	
    	for (int i = 0; i < totalAnimals - 1; i++) {
            int youngestAnimalPosition = i;

            for (int j = i + 1; j < totalAnimals; j++) {
                if (animals.get(j).getAge() < animals.get(youngestAnimalPosition).getAge()) {
                    youngestAnimalPosition = j;
                }
            }

            // swapping process
            Animal temp = animals.get(i);
            animals.set(i, animals.get(youngestAnimalPosition));
            animals.set(youngestAnimalPosition, temp);
        }
    }
    
    // Selection sort to sort animals by name
    public void sortAnimalsByName() {
        int totalAnimals = animals.size();

        for (int i = 0; i < totalAnimals - 1; i++) {
            int smallestNamePosition = i;

            for (int j = i + 1; j < totalAnimals; j++) {
                String currentName = animals.get(j).getName();
                String smallestName = animals.get(smallestNamePosition).getName();

                if (currentName.compareToIgnoreCase(smallestName) < 0) {
                    smallestNamePosition = j;
                }
            }

            // swapping process
            Animal temp = animals.get(i);
            animals.set(i, animals.get(smallestNamePosition));
            animals.set(smallestNamePosition, temp);
        }
    }

    // Search for an animal by name
    public Animal searchAnimalByName(String searchName) {
        for (Animal animal : animals) {
            if (animal.getName().equalsIgnoreCase(searchName)) {
                return animal; // found
            }
        }
        return null; // if not found
    }
    
    public List<Animal> getAnimals() {
        return animals;
    }

    public List<Person> getPersons() {
        return persons;
    }

    public List<Building> getBuildings() {
        return buildings;
    }

}