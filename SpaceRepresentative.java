package cs3331System;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.LinkedList;
import java.util.Scanner;

/** Enable the SpaceRepresentative to analyze long-term impact. */
interface ImpactAnalysis{
    /** Analyzes long-term impact. */
    public void longTermImpact() throws IOException;
}
/** Enable the SpaceRepresentative to generate a density report. */
interface DebrisDensityAnalysis{
    /** Generates a density report. */
    public void debrisDensityReport() throws IOException;
}

/** 
 * This class create a SpaceRepresentative object extends the GeneralMember and implements ImpactAnalysis, and DebrisDensityAnalysis interfaces 
 * to execute their its different functionalities.
 * @author Mia Villela
 * @author Anali Bailey*/
public class SpaceRepresentative extends GeneralMember implements ImpactAnalysis, DebrisDensityAnalysis {
    /** Constructs an Administrator object with no parameters. */
    public SpaceRepresentative(){
        super();
    };
    //new new
    /** Constructs an SpaceRepresentative object with all parameters. 
     * @param memberUsernameIn The username for the SpaceRepresentative object
     * @param memberPasswordIn The password for the SpaceRepresentative object
     * @param memberNameIn The name of the SpaceRepresentative object
     * @param memberTypeIn The type of account for the SpaceRepresentative object
    */
    public SpaceRepresentative(String memberUsernameIn, String memberPasswordIn, String memberNameIn, String memberTypeIn){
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

    /** Analyzes long-term impact by checking if a space object is more than 200 days old and has a conjunction count greater than 0. 
     * @throws IOException handles any error that may occur when writing to the file or handling LinkedList
    */
    public void longTermImpact() throws IOException{
        FileWriter myWriter = new FileWriter("LogFile.txt",true);
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        String[] headerRow = objectsList.remove(0);
        LinkedList<LEO> leoObjectsList = LEO.leoObjectInformation(objectsList, headerRow);

        for(int i = 0; i < leoObjectsList.size(); i++){
            LEO leo = leoObjectsList.get(i); 
            if(leo.days_old > 200 && leo.conjunction_count > 0){
                System.out.println(leo);
            }
        }

        String dateAndTime = currentDatetime();
        myWriter.write("["+dateAndTime+"] Space Representative queried long term impact of objects in LEO.\n");
        myWriter.close();
    }

    /** Generates a density report according to user-input of upper and lower limits.
     * @throws IOException handles any error that may occur when writing to the file or handling LinkedList
     */
    public void debrisDensityReport() throws IOException{
        FileWriter myWriter = new FileWriter("LogFile.txt",true);

        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        String[] headerRow = objectsList.remove(0);

        Scanner input = new Scanner(System.in);

        try{
            System.out.print("Enter a longitude value for the lower limit: ");
            double lowerlim = input.nextDouble();
            System.out.print("Enter a longitude value for the upper limit: ");
            double upperlim = input.nextDouble();

            int inRangeCntr = 0;

            int longitudeindex = 0;
            int recordidindex = 0;
            int satelliteindex = 0;
            int countryindex = 0;
            int orbitindex = 0;
            int yearindex = 0;
            System.out.println("Results based on user input...");

            for(int i = 0; i < headerRow.length; i++){
                if(headerRow[i].equals("longitude")){
                    longitudeindex = i;
                }
                else if(headerRow[i].equals("record_id")){
                    recordidindex = i;
                }
                else if(headerRow[i].equals("satellite_name")){
                    satelliteindex = i;
                }
                else if(headerRow[i].equals("country")){
                    countryindex = i;
                }
                else if(headerRow[i].equals("approximate_orbit_type")){
                    orbitindex = i;
                }
                else if(headerRow[i].equals("launch_year")){
                    yearindex = i;
                }
            }

            for(int i = 0; i < objectsList.size(); i++){
                String[] row = objectsList.get(i); 
                Double listLongitude = Double.parseDouble(row[longitudeindex]);
                if(listLongitude >= lowerlim && listLongitude <= upperlim){
                    inRangeCntr++;
                    System.out.println("Record ID: " + row[recordidindex] + ", Satellite Name: " + row[satelliteindex] + ", Country: "
                        + row[countryindex] + ", Orbit Type: " + row[orbitindex] + ", Launch Year: " + row[yearindex]);
                }
            }
            System.out.println("Total objects in longitude range... " + inRangeCntr);
        } catch(InputMismatchException e){
            System.out.println("Please provide either a decimal or whole number.");
        }

        String dateAndTime = currentDatetime();
        myWriter.write("["+dateAndTime+"] Space Representative queried Density Report.\n");
        myWriter.close();
    }
}
