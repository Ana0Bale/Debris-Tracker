package cs3331System;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
 * This class create a SpaceRepresentative object and implements the GeneralMember, ImpactAnalysis, and DebrisDensityAnalysis interfaces 
 * to execute their its different functionalities.
 * @author Mia Villela
 * @author Anali Bailey*/
public class SpaceRepresentative implements GeneralMember, DebrisDensityAnalysis {
    /** The name of the SpaceRepresentative. */
    public String name;
    /** The department of the SpaceRepresentative. */
    public String department;

    /** Constructs a SpaceRepresentative with a name and department.
     * @param nameIn The name of the SpaceRepresentative.
     * @param deptIn The department of the SpaceRepresentative. */
    public SpaceRepresentative(String nameIn, String deptIn){
        this.name = nameIn;
        this.department = deptIn;
    }

    /** 
     * Sets the name of the SpaceRepresentative.
     * @param nameIn The name of the SpaceRepresentative. */
    public void setName(String nameIn){
        this.name = nameIn;
    }
    
    /** Sets the department the SpaceRepresentative belongs to.
     *  @param departmentIn SpaceRepresentative's department. */
    public void setDepartment(String departmentIn){
        this.department = departmentIn;
    }
    
    /** Gets the name of the SpaceRepresentative.
     * @return The name of the SpaceRepresentative. */
    public String getName(){
        return this.name;
    }
    
    /** Gets the department of the SpaceRepresentative.
     * @return The department the SpaceRepresentative belongs to. */
    public String getDepartment(){
        return this.department;
    }

    public static String currentDatetime(){
        DateTimeFormatter datetimeFormat = DateTimeFormatter.ofPattern("[yyyy-MM-dd HH:mm:ss]");
        String dateAndTime = LocalDateTime.now().format(datetimeFormat);
        return dateAndTime;
    
    }

    /** Analyzes long-term impact. */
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

    /** Generates a density report. */
    public void debrisDensityReport() throws IOException{
        FileWriter myWriter = new FileWriter("LogFile.txt",true);
        //LinkedList<String[]> csvLinkedList = CSVFileReader.csvReader();

        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        String[] headerRow = objectsList.remove(0);

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a longitude value for the lower limit:");
        double lowerlim = input.nextDouble();
        System.out.print("Enter a longitude value for the lower limit:");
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
        System.out.println("Total objects in longitude range..." + inRangeCntr);

        String dateAndTime = currentDatetime();
        myWriter.write("["+dateAndTime+"] Space Representative queried Density Report.\n");
        myWriter.close();
    }
}
