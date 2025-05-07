package cs3331System;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** 
 * This interface is a blueprint with all methods needed to track space objects and assess debris orbits.
 *   @author Mia Villela */
interface TrackingSystem{
    /** Provides the information of all RocketBody. */
    public void trackRocketBodyInSpace() throws IOException;
    /** Provides the information of all Debris. */
    public void trackDebrisInSpace() throws IOException;
    /** Provides the information of all Payload. */
    public void trackPayloadInSpace() throws IOException;
    /** Provides the information of all Unknown objects. */
    public void trackUnknownInSpace() throws IOException;
    /** Provides the information of all space objects in LEO. */
    public void trackObjectsInLEO() throws IOException;
    /** Determines which Debris is still in orbit and have which have exited the orbit. The information is written to a text file. Orbital drift of all debris is also calculated.
     * Orbit status and orbital drift risk are added with two new columsn to the rso_metrics CSV file. */
    public void assessOrbitStatus() throws IOException;
}

/** 
 * This class implements the GeneralMember and TrackingSystem interfaces to perform the requests selected in the menu for the Scientist. 
 * Here the information of the specific object is gathered and printed out as well as added to a txt file and csv file.
 * @author Mia Villela
 * @author Anali Bailey */
public class Scientist extends GeneralMember implements TrackingSystem{ 
    /** Constructs the scientist. */
    Scientist(){
        super();
    };

    /** Constructs an Scientist object with all parameters.
     * @param memberUsernameIn The username for the Scientist object
     * @param memberPasswordIn The password for the Scientist object
     * @param memberNameIn The name of the Scientist object
     * @param memberTypeIn The type of account for the Scientist object
     */
    public Scientist(String memberUsernameIn, String memberPasswordIn, String memberNameIn, String memberTypeIn){
        super(memberUsernameIn,memberPasswordIn,memberNameIn,memberTypeIn);
    }
    /** 
     * Gather the currents date and time and formats it as a string that will serve to log activities in a file.
     * @return The current date and time. */
    public static String currentDatetime(){
        DateTimeFormatter datetimeFormat = DateTimeFormatter.ofPattern("[yyyy-MM-dd HH:mm:ss]");
        String dateAndTime = LocalDateTime.now().format(datetimeFormat);
        return dateAndTime;
    
    }
    /** Print out the information of all RocketBody and log the activity in the log file. 
     * @throws IOException handles any error that may occur when writing to the file or handling LinkedList
    */
    public void trackRocketBodyInSpace() throws IOException{
        FileWriter myWriter = new FileWriter("LogFile.txt",true);
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        String[] headerRow = objectsList.remove(0);
        LinkedList<RocketBody> rocketbodyObjectsList = RocketBody.rocketbodyObjectInformation(objectsList, headerRow);
        
        for(int i = 0; i < rocketbodyObjectsList.size(); i++){
            RocketBody rocketbody = rocketbodyObjectsList.get(i);
            System.out.println(rocketbody);
        }
        String dateAndTime = currentDatetime();
        myWriter.write("["+dateAndTime+"] Scientist queried all RocketBody.\n");
        myWriter.close();
    }

    /** Print out the information of all Debris and log the activity in the log file.
     * @throws IOException handles any error that may occur when writing to the file or handling LinkedList
     */
    public void trackDebrisInSpace() throws IOException{
        FileWriter myWriter = new FileWriter("LogFile.txt",true);
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        String[] headerRow = objectsList.remove(0);
        LinkedList<Debris> debrisObjectsList = Debris.debrisObjectInformation(objectsList, headerRow);
    
        for(int i = 0; i < debrisObjectsList.size(); i++){
            Debris debris = debrisObjectsList.get(i);
            System.out.println(debris);
        }
        String dateAndTime = currentDatetime();
        myWriter.write("["+dateAndTime+"] Scientist queried all Debris.\n");
        myWriter.close();
    }

    /** Print out the information of all Payload and log the activity in the log file.
     * @throws IOException handles any error that may occur when writing to the file or handling LinkedList
     */
    public void trackPayloadInSpace() throws IOException{
        FileWriter myWriter = new FileWriter("LogFile.txt",true);
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        String[] headerRow = objectsList.remove(0);
        LinkedList<Payload> payloadObjectsList = Payload.payloadObjectInformation(objectsList, headerRow);
        //LinkedList<Unknown> unknownObjectsList = Unknown.unknownObjectInformation(objectsList);
        for(int i = 0; i < payloadObjectsList.size(); i++){
            Payload payload = payloadObjectsList.get(i);
            System.out.println(payload);
        }
        String dateAndTime = currentDatetime();
        myWriter.write("["+dateAndTime+"] Scientist queried all Payload.\n");
        myWriter.close();
    }

    /** Print out the information of all Unknown objects and log the activity in the log file. 
    * @throws IOException handles any error that may occur when writing to the file or handling LinkedList
    */
    public void trackUnknownInSpace() throws IOException{
        FileWriter myWriter = new FileWriter("LogFile.txt",true);
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        String[] headerRow = objectsList.remove(0);
        LinkedList<Unknown> unknownObjectsList = Unknown.unknownObjectInformation(objectsList, headerRow);

        for(int i = 0; i < unknownObjectsList.size(); i++){
            Unknown unknown = unknownObjectsList.get(i);
            System.out.println(unknown);
        }
        String dateAndTime = currentDatetime();
        myWriter.write("["+dateAndTime+"] Scientist queried all Unknown.\n");
        myWriter.close();
    }

    /** Print out the information of all space objects in the LEO orbit and log the activity in the log file.
     * @throws IOException handles any error that may occur when writing to the file or handling LinkedList
     */
    public void trackObjectsInLEO() throws IOException{
        FileWriter myWriter = new FileWriter("LogFile.txt",true);
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        String[] headerRow = objectsList.remove(0);
        LinkedList<LEO> leoObjectsList = LEO.leoObjectInformation(objectsList, headerRow);

        for(int i = 0; i < leoObjectsList.size(); i++){
            LEO leo = leoObjectsList.get(i);
            System.out.println(leo);
        }
        String dateAndTime = currentDatetime();
        myWriter.write("["+dateAndTime+"] Scientist queried all objects in LEO.\n");
        myWriter.close();
    }

    /** Determine which Debris objects are still in orbit or have exited the orbit and write the findings in a txt file.
     * Determine the orbital drift of all debris and create two new columns in the rso_metrics CSV file with the drift risk and orbit status.
     * Log activity in the log file. 
     * @throws IOException handles any error that may occur when writing to the file or handling LinkedList*/
    public void assessOrbitStatus() throws IOException{
        FileWriter myWriter = new FileWriter("LogFile.txt",true);
        String dateAndTime = currentDatetime();
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        String[] headerRow = objectsList.remove(0);
        LinkedList<Debris> debrisObjectsList = Debris.debrisObjectInformation(objectsList, headerRow);
        FileWriter writer = new FileWriter("InOrbitFile.txt",true);

        Debris[] inOrbitDebris = new Debris[debrisObjectsList.size()];
        int inOrbitCount = 0;
        Debris[] outOfOrbitDebris = new Debris[debrisObjectsList.size()];
        int outOfOrbitCount = 0;

        String[] stillInOrbitArr = new String[debrisObjectsList.size()];
        String[] debrisRiskArr = new String[debrisObjectsList.size()];
        
        String stillInOrbit = "";
    
        for(int i = 0; i < debrisObjectsList.size(); i++){
            Debris debris = debrisObjectsList.get(i);
            String debrisOrbitType = debris.orbit_type;
            if (!(debrisOrbitType.equals("Unknown Orbit Category")) && debris.longtitude !=0 && debris.days_old < 15000 && debris.conjunction_count >= 1){
                stillInOrbit = "TRUE";
                inOrbitDebris[inOrbitCount] = debris;
                inOrbitCount++;

            }else if(debrisOrbitType.equals("Unknown Orbit Category") && debris.longtitude == 0 && debris.days_old > 15000 && debris.conjunction_count ==0){
                stillInOrbit = "FALSE";
                outOfOrbitDebris[outOfOrbitCount] = debris;
                outOfOrbitCount++;
            }
            stillInOrbitArr[i]=stillInOrbit;

            double orbitalDrift = debris.longtitude - debris.avg_longtitude;
            String debrisRisk;

            if (orbitalDrift > 50){
                debrisRisk = "HIGH";
            }else if(orbitalDrift > 10 && orbitalDrift < 49 ){
                debrisRisk = "MODERATE";
            }else{
                debrisRisk = "LOW";
            }
            debrisRiskArr[i]=debrisRisk;

        }   
        //write to text file
        writer.write("In Orbit debris count: "+ inOrbitCount +"\n");
        writer.write("Exited debris count: "+ outOfOrbitCount +"\n");
        writer.write("Exited debris information: \n");
        if(outOfOrbitCount == 0){
            writer.write("There is no current record of out of orbit debris.\n");
        }else{
            for(int i = 0; i < outOfOrbitDebris.length; i++){
                if(outOfOrbitDebris[i]!=null){
                    writer.write("["+ i+1 + "]"+ outOfOrbitDebris[i] + "\n");
                }
            }
        }
        writer.close();

        String inputFile = "rso_metrics.csv";
        String outputFile = "rso_metrics_modified.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))){
            String line;
            int counter = 0;
            PrintWriter pw = new PrintWriter(new FileWriter(outputFile));

            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                // Add new column header
                if (isFirstLine) {
                    pw.println(line + ",still_in_orbit,risk_level");
                    isFirstLine = false;
                }else{
                    // Split the line into columns
                    String[] columns = line.split(",");
                    
                    // Check if column 5 (index 4) equals "DEBRIS" - adjust index if needed
                    if (columns[5].equals("DEBRIS")) {
                        pw.println(line + "," + stillInOrbitArr[counter]+","+debrisRiskArr[counter]);
                        counter++;
                    } else {
                        // Write the line without adding the still_in_orbit value
                        pw.println(line);
                    }
                    
                }
            }
            pw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Orbit status and orbital drift of the debris have been added to their respective documents.\n");
        myWriter.write("["+dateAndTime+"] Scientist assessed orbit status of all debris.\n");
        myWriter.write("["+dateAndTime+"] "+inOrbitCount+" debris objects are still in orbit.\n");
        myWriter.write("["+dateAndTime+"] "+outOfOrbitCount+" debris objects have exited their orbit.\n");
        myWriter.write("["+dateAndTime+"] Scientist assessed orbital drift risk all debris.\n");
        myWriter.close();
    }
}