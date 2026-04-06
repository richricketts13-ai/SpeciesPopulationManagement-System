import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Species {

    //Fields
    private String name;
    private String habitats;
    private ConservationStatus status;
    private int population;
    private HashMap<LocalDate, Integer> populationHistory;

    //Constructor
    public Species(String name, String habitats, ConservationStatus status, int population) {

        setName(name);


        setHabitats(habitats);

        setStatus(status);

        this.populationHistory = new HashMap<>();

        setPopulation(population);

        this.populationHistory.put(LocalDate.now(), population);
        
    }

    // Getters and Setters Methods 

    public String getName() {
        return name;
    }

    public String getHabitats() {
        return habitats;
    }

    public ConservationStatus getStatus() {
        return status;
    }

    public int getPopulation() {
        return population;
    }

    public HashMap<LocalDate, Integer> getPopulationHistory() {
        
        return populationHistory;
    }

    public void setName(String name) {
        if (name == null) {

            System.out.println("Name cannot be null");

            return;
        }
        if (name.isEmpty()) {

            System.out.println("Name cannot be empty");

            return;
        }
        this.name = name;
    }

    public void setHabitats(String habitats) {

        if (habitats == null) {

            System.out.println("Habitats cannot be null");

            return;
        }
        if (habitats.isEmpty()) {

            System.out.println("Habitats cannot be empty");

            return;
        }
        this.habitats = habitats;
    }

    public void setStatus(ConservationStatus status) {

        if (status == null) {

            System.out.println("Status cannot be null");

            return;
        }
        this.status = status;
    }


    public void setPopulation(int population) {

        if (population < 0) {

            System.out.println("Population cannot be less than 0");

            return;
        }
        this.population = population;
        this.populationHistory.put(LocalDate.now(), population);
    }

    public void displayInfo() {

        System.out.println("Name: " + name);
        System.out.println();

        System.out.println("Habitats: " + habitats);
        System.out.println();

        System.out.println("Status: " + status);
        System.out.println();
        
        System.out.println("Population: " + population);
    }

    public void displayPopualtionHistory() {
        
        for(Map.Entry<LocalDate, Integer> entry : populationHistory.entrySet()) {
            
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }














    
    
}

