import java.util.*;

public class TrainConsistManagementApp {
    public static void main(String[] args) {

        System.out.println("=============================================");
        System.out.println("=== Train Consist Management Application ===");
        System.out.println("=============================================");

        List<String> trainConsist = new ArrayList<>();
        System.out.println("Train initalized successfully...");
        System.out.println("Initial Bogie Count : "+ trainConsist.size());
        System.out.println("Current Train Consist: " + trainConsist);

        System.out.println("Add Passenger Bogies to Train");

        List<String> passengerBogies = new ArrayList<>();
        String Bogies[] = {"Sleeper","Ac Chair","First Class"};

        for( String s : Bogies){
            passengerBogies.add(s);
        }

        System.out.println("After Adding Bogies : ");
        System.out.println("Passenger Bogies : "+passengerBogies);
        System.out.println();
        System.out.println("After Removing "+"AC Chair : ");

        passengerBogies.remove("Ac Chair");

        System.out.println(passengerBogies);

        System.out.println("Checking if "+"Sleeper"+"exists: ");
        System.out.println("Container Sleeper ? : "+ passengerBogies.contains("Sleeper"));

        System.out.println("Final Train Passenger Consist: ");
        System.out.println(passengerBogies);

        System.out.println();

        System.out.println("============================");
        System.out.println("UC3 - Track Unique Bogie IDs");
        System.out.println("=============================");

        Set<String> Bogie = new HashSet<>();

        Bogie.add("BG101");
        Bogie.add("BG102");
        Bogie.add("BG103");
        Bogie.add("BG104");
        Bogie.add("BG101");
        Bogie.add("BG102");

        System.out.println("Bogie IDs After insertion: ");
        System.out.println(Bogie);

        System.out.println("====================================");
        System.out.println("UC4 - Maintain Ordered Bogie Consist");
        System.out.println("=====================================");

        List<String> trainConsists = new LinkedList<>();
        trainConsists.add("Engine");
        trainConsists.add("Sleeper");
        trainConsists.add("AC");
        trainConsists.add("Cargo");
        trainConsists.add("Guard");

        System.out.println("After Inserting Pantry Car at position 2: ");
        trainConsists.add(2,"Pantry Car");

        System.out.println("After Removing First and Last Bogie");
        trainConsists.removeFirst();
        trainConsists.removeLast();

        System.out.println(trainConsists);

        System.out.println("");

    }
    
}
