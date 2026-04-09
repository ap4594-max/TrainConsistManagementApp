import java.util.ArrayList;
import java.util.List;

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


    }
    
}
