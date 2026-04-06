import java.util.Scanner;



public class SpeciesApp {
    public static void main(String[] args) {

        runMenu();







        
    }


    public static void runMenu() {

    RegionManager regionManager = new RegionManager();

    Scanner input = new Scanner(System.in);

    int choice = 0; 


   while (true) { 

       System.out.println("Species Management Main Menu");
       System.out.println("1. Species Management");
       System.out.println("2. Filtering");
       System.out.println("3. Growth Analysis");
       System.out.println("4. Population Analysis");

       choice = input.nextInt();
       input.nextLine();

       switch(choice) {

           case 1 ->{

            boolean running = true;

               while (running) {
                
               SpeciesManagementMenu();
               int speciesChoice = input.nextInt();
               input.nextLine();
               switch (speciesChoice) {
                   case 1 -> {
                   System.out.println("Enter species name: ");
                   String name = input.nextLine();
                   System.out.println("Enter habitats: ");
                   String habitats = input.nextLine();
                   System.out.println("Enter conservation status: ");
                   ConservationStatus status = ConservationStatus.valueOf(input.nextLine().toUpperCase());
                   System.out.println("Enter population: ");
                   int population = input.nextInt();
                   input.nextLine();
                   regionManager.addSpecies(name, habitats, status, population);
               }
                   case 2 -> {

                    System.out.println("Enter species name: ");
                    String name = input.nextLine();
                    regionManager.removeSpecies(name);

                   }
                   case 3 -> {

                    System.out.println("Enter species name: ");
                    String name = input.nextLine();

                    System.out.println("Enter new population: ");
                    int population = input.nextInt();
                    input.nextLine();

                    regionManager.updatePopulation(name, population);
                   }
                   case 4 -> {
                    regionManager.displayAllSpecies();
                   }
                   case 5 -> {
                    System.out.println("Enter species name: ");
                    String name = input.nextLine();

                    Species species = regionManager.findSpeciesByName(name);

                    if (species != null) {

                        species.displayInfo();
                    }
                
                   }
                   case 6 -> {
                       running = false;
                   }
                   default -> {
                       System.out.println("Invalid choice");
                   }
                }

            }
              

           }

           
             case 2 -> {
           // Filtering menu

           boolean filtering = true;

           while (filtering) {

            FilteringMenu();

            int filterChoice = input.nextInt();
            input.nextLine();

            switch (filterChoice) {
                case 1 -> {
                    // Filter by habitat
                    System.out.println("Enter habitat: ");
                    String habitat = input.nextLine();
                    regionManager.filterSpeciesByHabitat(habitat);
                }
                case 2 -> {
                    // Filter by conservation status
                    System.out.println("Enter conservation status: ");
                    ConservationStatus status = ConservationStatus.valueOf(input.nextLine().toUpperCase());
                    regionManager.filterByStatus(status);
                }
                case 3 -> {
                    
                    regionManager.sortByGrowthRate();
                }
                case 4 -> {
                    filtering = false;
                }
                default -> {
                    System.out.println("Invalid choice");
                }
            }
               
           }
       }
       case 3 -> {
           // Growth Analysis
           boolean growthAnalysis = true;

           while (growthAnalysis) {

            GrowthAnalysisMenu();

            int growthChoice = input.nextInt();
            input.nextLine();
            switch (growthChoice) {
                case 1 -> {
                    System.out.println("Enter Species name: ");
                    String name = input.nextLine();
                    double growthRate = regionManager.speciesGrowthRate(name);
                    System.out.println("Growth rate: " + growthRate);
                }
                case 2 -> {
                     

                    regionManager.positiveGrowthRate();
                }
                case 3 -> {
                    regionManager.negativeGrowthRate();
                }
                case 4 -> {
                    
                    regionManager.maxGrowthRate();
                }
                case 5 ->{
                    regionManager.minGrowthRate();
                }
                case 6 -> {
                    System.out.println("Enter number of species to display: ");
                    int n = input.nextInt();
                    input.nextLine();
                    regionManager.topGrowthRateSpecies(n);
                }
                case 7 -> {
                     growthAnalysis = false;
                }
                
                default -> {
                    System.out.println("Invalid choice");
                }

            }
        }
    }
    case 4 -> {
        // Population Analysis
        boolean populationAnalysis = true;

        while (populationAnalysis) {

            PopulationAnalysisMenu();

            int populationChoice = input.nextInt();

            input.nextLine();

            switch (populationChoice) {
                case 1 -> {
                    double avgPopulation = regionManager.findAveragePopulation();
                    System.out.println("Average population of all species " + avgPopulation);
                }
                case 2 -> {
                    System.out.println("Enter species name: ");
                    String name = input.nextLine();
                     double avg = regionManager.averageofSpecies(name);
                    System.out.println("Average population of " + name + " is " + avg);
                }
                case 3 -> {
                    regionManager.maxPopulation();
                }
                case 4 -> {
                    regionManager.minPopulation();
                }
                case 5 -> {
                    System.out.println("Enter species name: ");
                    String name = input.nextLine();
                     int earliest =  regionManager.getEarliestPopulation(name);
                    System.out.println("Earliest population of " + name + " is " + earliest);
                }
                case 6 -> {
                    System.out.println("Enter species name: ");
                    String name = input.nextLine();
                    int latest = regionManager.getLatestPopulation(name);
                    System.out.println("Latest population of " + name + " is " + latest);
                }
                case 7 -> {
                    System.out.println("Enter number of species to display: ");
                    int n = input.nextInt();
                    input.nextLine();
                    regionManager.topNPopulation(n);
                }
                case 8 -> {
                    populationAnalysis = false;
                }
                default -> {
                    System.out.println("Invalid choice");
                }
            }
        }
        
    }

 }
}
    
           

       


       

   
   















   
}

public static void SpeciesManagementMenu() {
               System.out.println("Species Management");
               System.out.println("1. Add Species");
               System.out.println("2. Remove Species");
               System.out.println("3. Update Population");
               System.out.println("4. Display All Species");
               System.out.println("5. Find Species by Name");
               System.out.println("6. Go Back");
               System.out.print("Enter your choice: ");

}





public static void FilteringMenu() {
System.out.println(" Filtering Menu");
System.out.println("1. Filter by Habitat");
System.out.println("2. Filter by Conservation Status");
System.out.println("3. Filter by Growth Rate");
System.out.println("4. Go Back");
System.out.print("Enter your choice: ");
}






public static void GrowthAnalysisMenu() {
System.out.println("Growth Analysis Menu");
System.out.println("1. Species Growth Rate");
System.out.println("2. Species with Positive Growth Rate");
System.out.println("3. Species with Negative Growth Rate");
System.out.println("4.Maximum Species Growth Rate");
System.out.println("5. Minimum Species Growth Rate");
System.out.println("6. Top N Species by Growth Rate");
System.out.println("7. Go Back");
System.out.print("Enter your choice: ");
}





public static void PopulationAnalysisMenu() {
System.out.println("Population Analysis Menu");
System.out.println("1. Average Population Of All Species");
System.out.println("2. Average Population of Certain Species");
System.out.println("3. Maximum Population of Species");
System.out.println("4. Minimum Population of Species");
System.out.println("5. Earliest Species Population");
System.out.println("6. Latest Species Population");
System.out.println("7. Top N Species by Population");
System.out.println("8. Go Back");
System.out.print("Enter your choice: ");



}



 














}