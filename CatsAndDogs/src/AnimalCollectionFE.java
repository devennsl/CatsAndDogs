
import java.util.Objects;
import java.util.Scanner;

/*
 * Deven Dennis
 */

public class AnimalCollectionFE {
//Scanner
public static final Scanner keyboard = new Scanner(System.in);
public static AnimalCollection aCollection =  new AnimalCollection();

public static void main(String[] args) throws Exception {

    boolean quit = false;
    while(!quit) {
        //Start
        System.out.println("Welcome to the Animal Collection!\r\n" + //
                        "\r\n" + //
                        "Enter 1. To Add an Animal.\r\n" + //
                        "\r\n" + //
                        "Enter 2. To Remove an Animal.\r\n" + //
                        "\r\n" + //
                        "Enter 9. To Quit.");
        int choice = keyboard.nextInt();
        keyboard.nextLine();
            switch(choice) {
                case 1:
                    addAnimal();
                    break;
                case 2:
                    removeAnimal();
                    break;
                case 9:
                    System.out.println("Bye!");
                    quit = true;
            }   
            
        }


    } 
    public static void addAnimal() {
        System.out.println("Enter the kind of Animal.\r\n" + //
                        "1. For Animal\r\n" + //
                        "\r\n" + //
                        "2. For Cat\r\n" + //
                        "\r\n" + //
                        "3. For Dog\r\n" + //
                        "\r\n" + //
                        "4. For House Cat\r\n" + //
                        "\r\n" + //
                        "5. For Leopard\r\n" + //
                        "\r\n" + //
                        "6. For Domestic Dog\r\n" + //
                        "\r\n" + //
                        "7. For Wolf");
        int kind = keyboard.nextInt();
        keyboard.nextLine();
        System.out.println("Enter the Animal's name.");
        String name = keyboard.nextLine();
        System.out.println("Enter the Animal's weight."); 
        double weight = keyboard.nextDouble();
        keyboard.nextLine();

        Animal a = null;

        if (kind == 2) {
            System.out.println("Enter the Cat's mood. \"sleepy\", \"playful\", \"hungry\""); 
            String mood = keyboard.nextLine();
            a = new Cat(name, weight, mood);
        }
        else if (kind == 3) {
            System.out.println("Enter the Dog's Energy Level (0-100)");
            int energy = keyboard.nextInt();
            keyboard.nextLine();
            a = new Dog(name, weight, energy);
        }
        else if (kind == 4) {
            System.out.println("Enter the Cat's mood. \"sleepy\", \"playful\", \"hungry\""); 
            String mood = keyboard.nextLine();
            System.out.println("Enter the House Cat's Type. \"short hair\", \"ragdoll\", \"sphinx\", \"scottish fold\"");
            String type = keyboard.nextLine();
            HouseCat h = new HouseCat(name, weight, mood, type);
            h.setName(name);
            h.setWeight(weight);
            h.setMood(mood);
            h.setType(type);
            a = h;
        }
        else if (kind == 5) {
            System.out.println("Enter the Cat's mood. \"sleepy\", \"playful\", \"hungry\""); 
            String mood = keyboard.nextLine();
            System.out.println("Enter the Leopard's Spots (>=1)");
            int spots = keyboard.nextInt();
            keyboard.nextLine();
            a = new Leopard(name, weight, mood, spots);
        }
        else if (kind == 6) {
            System.out.println("Enter the Dog's Energy Level (1-100)");
            int energy = keyboard.nextInt();
            keyboard.nextLine();
            System.out.println("Enter the Dog's Type. \"retriever\", \"terrier\", \"husky\", \"mutt\"");
            String type = keyboard.nextLine();
            a = new DomesticDog(name, weight, energy, type);
        }
        else if (kind == 7) {
            System.out.println("Enter the Wolf's Energy Level");
            int energy = keyboard.nextInt();
            keyboard.nextLine();
            System.out.println("Enter the Wolf's Pack Leader Name");
            String pack = keyboard.nextLine();
            a = new Wolf(name, weight, energy, pack);
        } 
        else {
            a = new Animal(name, weight);
        }

        aCollection.add(a);
    }    
    
    public static void removeAnimal() {
        System.out.println("Enter the kind of Animal.\r\n" + //
                        "1. For Animal" + //
                        "\r\n" + ///
                        "2. For Cat\r\n" + //
                        "\r\n" + //
                        "3. For Dog\r\n" + //
                        "\r\n" + //
                        "4. For House Cat\r\n" + //
                        "\r\n" + //
                        "5. For Leopard\r\n" + //
                        "\r\n" + //
                        "6. For Domestic Dog\r\n" + //
                        "\r\n" + //
                        "7. For Wolf");
        int kind = keyboard.nextInt();
        keyboard.nextLine();
        System.out.println("Enter the animal's name");
        String name = keyboard.nextLine();
        System.out.println("Enter the animal's weight");
        double weight = keyboard.nextDouble();
        keyboard.nextLine();

        Animal a = null;

        if (kind == 2) a = new Cat(name, weight, "sleepy");
        else if (kind == 3) a = new Dog(name, weight, 50);
        else if (kind == 4) a = new HouseCat(name, weight, "sleepy", "short hair");
        else if (kind == 5) a = new Leopard(name, weight, "sleepy", 1);
        else if (kind == 6) a = new DomesticDog(name, weight, 50, "retriever");
        else if (kind == 7) a = new Wolf(name, weight, 50, "none");
        else a = new Animal(name, weight);

        aCollection.remove(a);
    }
}

class AnimalCollection {
    public static final int DEF_SIZE = 100;
    private Animal[] animals = new Animal[DEF_SIZE];
    private int count = 0;

    public void add(Animal a) {
        if (count < DEF_SIZE && a != null) {
            animals[count] = a;
            count++;
        }
        printAll(); // print after adding
    }

    public void remove(Animal a) {
        if (a == null) return;
        for (int i = 0; i < count; i++) {
            if (animals[i].equals(a)) {
                for (int j = i; j < count - 1; j++) {
                    animals[j] = animals[j + 1];
                }
                animals[count - 1] = null;
                count--;
                break;
            }
        }
        printAll(); // print after removing
    }
    //print values
    public void printAll() {
        System.out.println("----------------------");
        for (int i = 0; i < count; i++) {
            System.out.println(animals[i]);
            System.out.println("----------------------");
        }
    }
}

class Animal {
    private String name;
    private double weight;

    Animal(String name, double weight) {
        if(name != null) {
            this.name = name;
        } else {
            name = "none";
        }

        if(weight < 0.0) {
            weight = 1.0;
        } else {
           this.weight = weight;
        }
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }
    public String getName() {
        return name;
    }
    public double getWeight() {
        return weight;
    }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        final Animal other = (Animal) obj;
        if (Double.doubleToLongBits(this.weight) != Double.doubleToLongBits(other.weight)) return false;
        return Objects.equals(this.name, other.name);
    }
    public String toString() {
        return "Animal name: " + name + "\nweight: " + weight + ".";
    }   
}

class Cat extends Animal {
    private String mood;
//Construct Cat
    Cat(String name, double weight, String mood) {
        super(name, weight);
        if(mood.equalsIgnoreCase("Sleepy") ||
        mood.equalsIgnoreCase("Playful") ||
        mood.equalsIgnoreCase("Hungry")) {
            this.mood = mood;
        } else {
            this.mood = "Sleepy";
        }
    }
    public String getMood() { 
        return mood; }
    public void setMood(String mood) { 
        this.mood = mood; 
    }
    @Override
    public String toString() {
        return "Cat Name: " + getName() + "\nWeight: " + getWeight() + "\nMood: " + mood + ".";
    }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!super.equals(obj)) return false;
        if (getClass() != obj.getClass()) return false;
        Cat other = (Cat) obj;
        if (mood == null) return other.mood == null;
        return mood.equals(other.mood);
    }   
}

class Dog extends Animal {

    private int energyLevel;

    public Dog(String name, double weight, int energyLevel) {
        super(name, weight);
        if(energyLevel < 1 || energyLevel > 100) {
            this.energyLevel = 50;
        } else {
            this.energyLevel = energyLevel;
        }
    }
    public int getEnergyLevel() {
         return energyLevel; 
        }
    public void setEnergyLevel(int energyLevel) { 
        this.energyLevel = energyLevel; 
    }
    public String toString() { 
        return "Dog Name: " +getName()+ "\nWeight: "+getWeight()+ "\nEnergy Level: "+energyLevel; 
    }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        final Dog other = (Dog) obj;
        return this.energyLevel == other.energyLevel;
    } 
}

class HouseCat extends Cat{
   private String type;

    public HouseCat(String name, double weight, String mood, String type) {
        super(name, weight, mood);
        if(type.equalsIgnoreCase("short hair") ||
        (type.equalsIgnoreCase("ragdoll")) ||
        (type.equalsIgnoreCase("sphinx")) ||
        (type.equalsIgnoreCase("Scottish fold")))
        {
            this.type = type;
        } else {
            this.type = "short hair";
        }
    }
    public String getType() { 
        return type; 
    }
    public void setType(String type) {
         this.type = type; 
        }
    @Override
    public String toString() {
        return "House Cat Name: "+getName()+"\nWeight: "+getWeight()+"\nMood: "+getMood()+"\nType: "+type;
    }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        final HouseCat other = (HouseCat) obj;
        return Objects.equals(this.type, other.type);
    }    
}

class Leopard extends Cat {
    private int numberOfSpots;
//Construct 
    public Leopard(String name, double weight, String mood, int numberOfSpots) {
        super(name, weight, mood);
        if(numberOfSpots < 1){
            this.numberOfSpots = 1;
        } else {
            this.numberOfSpots = numberOfSpots;
        }
    }
    public int getNumberOfSpots() { 
        return numberOfSpots; 
    }
    public void setNumberOfSpots(int numberOfSpots) { 
        this.numberOfSpots = numberOfSpots; 
    }
    public String toString() {
         return "Leopard Name: "+getName()+"\nWeight: "+getWeight()+"\nMood: "+getMood()+"\nSpots: "+numberOfSpots; 
        }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        final Leopard other = (Leopard) obj;
        return true;
    }
}

class DomesticDog extends Dog{
    private String type;

    public DomesticDog(String name, double weight, int energyLevel, String type) {
        super(name, weight, energyLevel);
    
        if(type.equalsIgnoreCase("retriever") ||
        type.equalsIgnoreCase("terrier") ||
        type.equalsIgnoreCase("husky") ||
        type.equalsIgnoreCase("mutt"))
        {
            this.type = type;
        } else {
            this.type = "retriever";
        }
    }
    public String getType() { 
        return type; 
    }
    public void setType(String type) { 
        this.type = type; 
    }
    public String toString() { 
        return "Domestic Dog Name: "+getName()+"\nWeight: "+getWeight()+"\nEnergy Level: "+getEnergyLevel()+"\nType: "+type; 
    }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        final DomesticDog other = (DomesticDog) obj;
        return true;
    }
}

class Wolf extends Dog {
    private String packLeaderName;

    public Wolf(String name, double weight, int energyLevel, String packLeaderName) {
        super(name, weight, energyLevel);

        if(packLeaderName != null) {
            this.packLeaderName = packLeaderName;
        } else {
            this.packLeaderName = "none";
        }
    }

    public String getPackLeaderName() { 
        return packLeaderName; 
    }
    public void setPackLeaderName(String packLeaderName) { 
        this.packLeaderName = packLeaderName; 
    }
    public String toString() { 
        return "Wolf Name: "+getName()+"\nWeight: "+getWeight()+"\nEnergy Level: "+getEnergyLevel()+"\nPack Leader Name: "+packLeaderName;
    }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        final Wolf other = (Wolf) obj;
        return Objects.equals(this.packLeaderName, other.packLeaderName);
    }
}
