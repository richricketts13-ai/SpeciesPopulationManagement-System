import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;


public class RegionManager {
    
    //Fields
    private ArrayList<Species> species;


    //Constructor
    public RegionManager() {

        this.species = new ArrayList<>();
    }

    public void addSpecies(String name, String habitats, ConservationStatus status, int population) {

        if (name == null || name.isEmpty()) {

            System.out.println("Name cannot be null or empty.");

            return;
        }
        if (habitats == null || habitats.isEmpty()) {

            System.out.println("Habitat cannot be null or empty.");

            return;
        }
        if (status == null) {

            System.out.println("Conservation status cannot be null.");

            return;
        }
        if (population < 0) {

            System.out.println("Population cannot be less than 0.");

            return;
        }

        for (Species species : this.species) {

            if (name.equals(species.getName()) && habitats.equals(species.getHabitats()) && status.equals(species.getStatus()) && population == species.getPopulation()) {

                System.out.println("Species already exists.");
                return;
                
            }
        }

        Species newSpecies = new Species(name, habitats, status, population);

        this.species.add(newSpecies);

        System.out.println("Species added successfully.");
    }




    public void removeSpecies(String name) {

        if (name == null || name.isEmpty()) {

            System.out.println("Name cannot be null or empty.");

            return;
        }
        for (int i = 0; i < this.species.size(); i++) {

            if (this.species.get(i).getName().equals(name)) {

                this.species.remove(i);

                System.out.println("Species removed successfully.");
                return;
            }

        }
        System.out.println("Species not found.");
      }






      public Species findSpeciesByName(String name) {

        if (name == null || name.isEmpty()) {

        System.out.println("Name cannot be null or empty.");
        return null;
    }
    for (Species species : this.species) { 

        if (species.getName().equals(name)) {
            return species;
        }
    }
    return null;
}





public void displayAllSpecies() {

  
    for (Species spec: this.species) {

        spec.displayInfo();
    }
}

public void filterByStatus(ConservationStatus status) {

    boolean found = false;

    if (status == null) {

        System.out.println("Status cannot be null.");
        return;
    }

    for (Species spec: this.species) {

        if (spec.getStatus() == status) {
            
            spec.displayInfo();
            found = true;
            
        }
    }
    if (found == false) {

        System.out.println("No species found with the specified status.");
    }

    
}




public void updatePopulation(String name,int population) {

    if (name == null || name.isEmpty()) {

        System.out.println("Invalid name cannot be null or empty.");
        return;
    }
    if (population < 0) {

        System.out.println("Invalid population cannot be negative.");
        return;
    }

     Species species = findSpeciesByName(name);

    if (species == null) {

        System.out.println("Species invalid cannot be found.");
        return;
    }
    species.setPopulation(population);

    System.out.println("Population updated successfully.");

    }





    public void filterSpeciesByHabitat(String habitat) {

        boolean found = false;

        if (habitat == null || habitat.isEmpty()) {

            System.out.println("Habitat cannot be null or empty.");
            return;
        }

        for (Species spec: this.species) {

            if (spec.getHabitats().equals(habitat)) {

                spec.displayInfo();
                found = true;
            }
        }
        if (found == false) {
            System.out.println("No species found with the specified habitat.");
        }
        
    }





    public int getLatestPopulation(String name) {

        Species species = findSpeciesByName(name);

        if (species == null) {

            System.out.println("Species invalid cannot be found.");
            return -1;
    }

    int latestPopulation = 0;

    LocalDate latestDate = null;

    if (species.getPopulationHistory().isEmpty()) {

        System.out.println("No population history found.");
        return -1;
    }

    for(Map.Entry<LocalDate, Integer> entry : species.getPopulationHistory().entrySet()) {

        LocalDate date = entry.getKey();
        int population = entry.getValue();

        if (latestDate == null || date.isAfter(latestDate)) {

            latestDate = date;
            latestPopulation = population;
        }
    }
    return latestPopulation;
    }


    public int getEarliestPopulation(String name) {

        if (name == null || name.isEmpty()) {

            System.out.println("Invalid name cannot be null or empty.");
            return -1;
        }

        Species species = findSpeciesByName(name);

        if (species == null) {

            System.out.println("Species invalid cannot be found.");
            return -1;
        }

        int earliestPopulation = 0;

        LocalDate earliestDate = null;

        if (species.getPopulationHistory().isEmpty()) {

            System.out.println("No population history found.");

            System.out.println();
            return -1;
        }

        for (Map.Entry<LocalDate, Integer> entry : species.getPopulationHistory().entrySet()) {

            LocalDate date = entry.getKey();
            int population = entry.getValue();

            if (earliestDate == null || date.isBefore(earliestDate)) {

                earliestDate = date;
                earliestPopulation = population;
            }
            
        }
        return earliestPopulation;
    }
    



    public int findAveragePopulation() {

        int total = 0;

        if (this.species.isEmpty()) {

            System.out.println("No species found.");
            return 0;
        }

        for (Species spec: this.species) {

            total += spec.getPopulation();
        }
        return total / this.species.size();
    }





    public int averageofSpecies(String name) {

        if (name == null || name.isEmpty()) {

            System.out.println("Invalid name cannot be null or empty.");
            return -1;
        }

        Species species = findSpeciesByName(name);

        if (species == null) {

            System.out.println("Species invalid cannot be found.");
            return -1;
        }

        int total = 0;

        int count = 0;

        for(Map.Entry<LocalDate, Integer> entry : species.getPopulationHistory().entrySet()) {

            LocalDate date = entry.getKey();

            int population = entry.getValue();

            total += population;

            count++;
        }
        if (count == 0) {
            System.out.println("No population history found.");

            return 0;
        } else {
           

            return total / count;
        } 
    }




    public double speciesGrowthRate(String name) {

        if (name == null || name.isEmpty()) {

            System.out.println("Name cannot be null or empty.");
            return -1;
        }
        Species species = findSpeciesByName(name);

        if (species == null) {

            System.out.println("Species invalid cannot be found.");
            return -1;
        }
        
        int earliest = getEarliestPopulation(name);
        int latest = getLatestPopulation(name);

        if (earliest == 0 || latest == -1) {

            System.out.println("Population history not found.");
            return -1;
        }

        double growthRate = (double)(latest - earliest) / earliest;

        return growthRate;
    }


    public void positiveGrowthRate() {
        boolean found = false;

        if (this.species.isEmpty()) {

            System.out.println("No species found.");
            return;
        }
        System.out.println("Species with positive growth rate:");

        for (Species spec: this.species) {

            double growthRate = speciesGrowthRate(spec.getName());

            if (growthRate == -1){
                continue;
            }
            if (growthRate > 0) {

               spec.displayInfo();

               System.out.println("Growth rate: " + growthRate);

               found = true;
            }
        }
        if (found == false) {
             System.out.println("No species found with positive growth rate.");
        }
       
    }




    public void negativeGrowthRate() {

        boolean found = false;

        if (this.species.isEmpty()) {

            System.out.println("No species found.");
            return;
        }
        System.out.println("Species with negative growth rate:");

        for (Species spec: this.species) {

            double growthRate = speciesGrowthRate(spec.getName());

            if (growthRate == -1){
                continue;
            }
            if (growthRate < 0) {

               spec.displayInfo();

               System.out.println("Growth rate: " + growthRate);
               found = true;
            }
        }
        if (found == false) {

        System.out.println("No species found with negative growth rate.");
        }


    }

    public double maxGrowthRate() {

        if (this.species.isEmpty()) {

            System.out.println("No species found.");
            return -1;
        }
        double maxGrowthRate = Double.NEGATIVE_INFINITY;

        Species topSpecies = null;

        for (Species spec: this.species) {

            double growthRate = speciesGrowthRate(spec.getName());
            if (growthRate == -1){
                continue;
            }
            if (growthRate > maxGrowthRate) {

                maxGrowthRate = growthRate;
                topSpecies = spec;
            }
        }
        if (topSpecies != null) {

            topSpecies.displayInfo();

            System.out.println("Growth rate: " + maxGrowthRate);
        }
        return maxGrowthRate;
    }


    public double minGrowthRate() {

        if (this.species.isEmpty()) {

            System.out.println("No species found.");
            return -1;
        }

        Species bottomSpecies = null;
        double minGrowthRate = Double.POSITIVE_INFINITY;

        for (Species spec: this.species) {

            double growthRate = speciesGrowthRate(spec.getName());

            if (growthRate == -1){
                continue;
            }
            if (growthRate < minGrowthRate) {

                minGrowthRate = growthRate;
                bottomSpecies = spec;
            }
        }
        if (bottomSpecies != null) {

            bottomSpecies.displayInfo();

            System.out.println("Growth rate: " + minGrowthRate);
        }
        return minGrowthRate;
    }



    

    public void sortByGrowthRate() {

        if (this.species.isEmpty()) {

            System.out.println("No species found.");
            return;
        }

        ArrayList<Species> sortedSpecies = new ArrayList<>(this.species);

        sortedSpecies.sort(Comparator.comparingDouble(species -> speciesGrowthRate(species.getName())));

        for (Species spec: sortedSpecies) {

            spec.displayInfo();
            System.out.println("Growth rate: " + speciesGrowthRate(spec.getName()));
            System.out.println();


        }
    }





    public void topGrowthRateSpecies(int n) {

        if (n < 0) {
            System.out.println("Invalid number of species.");
            return;
        }

        if (this.species.isEmpty()) {
            System.out.println("No species found.");
            return;
        }

        ArrayList<Species> sortedSpecies = new ArrayList<>(this.species);

        sortedSpecies.sort(Comparator.comparingDouble((Species species) -> speciesGrowthRate(species.getName())).reversed());

        for (int i = 0; i < Math.min(n, sortedSpecies.size()); i++) {

            sortedSpecies.get(i).displayInfo();

            System.out.println("Growth rate: " + speciesGrowthRate(sortedSpecies.get(i).getName()));
            System.out.println();
        }
    
    }


    public int maxPopulation () {

        if (this.species.isEmpty()) {
            System.out.println("No species found.");
            return -1;
        }
        int maxPopulation = Integer.MIN_VALUE;

        Species maxSpecies = null;

        for (Species spec: this.species){
            int population = spec.getPopulation();
            if (population > maxPopulation) {
                maxPopulation = population;
                maxSpecies = spec;
            }

        }
        
        if (maxSpecies != null) {
                maxSpecies.displayInfo();
                System.out.println("Population: " + maxPopulation);
            } else {
                System.out.println("No species found.");
            }

        return maxPopulation;
    }



    public int minPopulation () {

        if (this.species.isEmpty()) {

            System.out.println("No species found.");
            return -1;
        }

        Species minSpecies = null;
        int minPopulation = Integer.MAX_VALUE;

        for (Species spec: this.species) {

            int population = spec.getPopulation();

            if (population < minPopulation) {
                minPopulation = population;
                minSpecies = spec;
            }
            
            
        }
        if (minSpecies != null) {

                minSpecies.displayInfo();
                System.out.println("Population: " + minPopulation);
                System.out.println();
            } else {
                System.out.println("No species found.");
            }


        return minPopulation;
    }


    public void topNPopulation (int n) {

        if (n > this.species.size() || n < 0) {

            System.out.println("Invalid number of species.");
            return;
        }

        if (this.species.isEmpty()) {

            System.out.println("No species found.");
            return;
        }

        ArrayList<Species> sortedSpecies = new ArrayList<>(this.species);

        sortedSpecies.sort(Comparator.comparingInt(Species::getPopulation).reversed());

        for (int i = 0; i < Math.min(n, sortedSpecies.size()); i++) {

            sortedSpecies.get(i).displayInfo();
            
            System.out.println("Population: " + sortedSpecies.get(i).getPopulation());
        }


    }





















































}





















    
    
    


















    


