package cs3331System;

import java.util.LinkedList;

/** This class is a representation of the classifications that fall under and define a "Space Object"
 * @author Anali Bailey
 * @version 1.0*/
public class SpaceObject{
    /** The record ID number for a specific space object */
    String record_id;
    /** The satellite name for a specific space object */
    String satellite_name;
    /** The country of origin for a specific space object */
    String country;
    /** The orbit type for a specific space object */
    String orbit_type;
    /** The object type for a specific space object */
    String object_type;
    /** The year a specific space object was launched */
    int launch_year;
    /** The longtitude for a specific space object */
    double longtitude;
    /** The average longtitude for a specific space object */
    double avg_longtitude;
    /** The geohash for a specific space object */
    String geohash;
    /** The number of days old a specific space object is */
    int days_old;
    /** The conjunction count number for a specific space object */
    int conjunction_count; 

    /** This is a constructor for SpaceObject that initializes default values 
    * @param record_id The record ID number for a specific space object
    * @param satellite_name The satellite name for a specific space object
    * @param country The country of origin for a specific space object
    * @param orbit_type The orbit type for a specific space object
    * @param object_type The object type for a specific space object
    * @param launch_year The year a specific space object was launched
    * @param longtitude The longtitude for a specific space object
    * @param avg_longtitude The average longtitude for a specific space object
    * @param geohash The geohash for a specific space object
    * @param days_old The number of days old a specific space object is
    * @param conjunction_count The conjunction count number for a specific space object */
    public SpaceObject(String record_id, String satellite_name, String country, String orbit_type,String object_type,int launch_year,
                        double longtitude, double avg_longtitude, String geohash, int days_old, int conjunction_count){
        this.record_id = record_id;
        this.satellite_name = satellite_name;
        this.country = country;
        this.orbit_type = orbit_type;
        this.object_type = object_type;
        this.launch_year = launch_year;
        this.longtitude = longtitude;
        this.avg_longtitude = avg_longtitude;
        this.geohash = geohash;
        this.days_old = days_old;
        this.conjunction_count = conjunction_count;
    }

    /** This is an overriden contructor for SpaceObject that initializes the locations of where to find the default values in the csv
    * @param row A type of String Array that sets the retrieves the data from said "location", the value in parenthesis, in the csv */
    public SpaceObject(String[] row){
        this.record_id = row[0];
        this.satellite_name = row[2];
        this.country = row[3];
        this.orbit_type = row[4];
        this.object_type = row[5];
        this.launch_year = Integer.parseInt(row[6]);
        this.longtitude = Double.parseDouble(row[8]);
        this.avg_longtitude = Double.parseDouble(row[9]);
        this.geohash = row[10];
        this.days_old = Integer.parseInt(row[19]);
        this.conjunction_count = Integer.parseInt(row[20]);
    }

    /** An overridden method that returns a readable message with all details of space objects
    * @return a readable String with located details for each each defined attribute for a space object */
    @Override
    public String toString(){
        return "Record ID: "+record_id + ", Satellite Name: " + satellite_name + ", Country: " + country +  ", Orbit Type: " + orbit_type +", Object Type: " + object_type + ", Launch Year: " + launch_year + ", Longtitude: " + longtitude +", Average Longtitude: " + avg_longtitude +", Geohash: "+ geohash + ", Days Old: " + days_old + ", Conjunction Count: " + conjunction_count +"\n";
    }
}

/** This class represents the space object labeled "Debris" and inherits all attributes of SpaceObject class
 * @author Anali Bailey
 * @version 1.0
 */
class Debris extends SpaceObject{
    /** This is a constructor for Debris that calls the overriden constructor from SpaceObject
     * @param row A type of String Array that sets the retrieves the data from said "location", the value in parenthesis, in the csv */
    public Debris(String[] row){
        super(row);
    }
    /** Creates a LinkedList for the space objects only labeled as "debris" by checking if the keyword matches to the space object
     * @param csvlinkedList the full LinkedList retrieved from the CSVFileReader which includes all data for space objects
     * @return A LinkedList loaded with all instances that are only labeled as "debris"
     */
    public static LinkedList<Debris> debrisObjectInformation(LinkedList<String[]> csvlinkedList){
        LinkedList<Debris> debrisObjectsList = new LinkedList<>();
        for(int i = 0; i < csvlinkedList.size(); i++){
            String[] row =  csvlinkedList.get(i);
            if(row[5].equals("DEBRIS")){
                debrisObjectsList.add(new Debris(row));
            }
        }
        return debrisObjectsList;
    }
}

/** This class represents the space object labeled "Rocket Body" and inherits all attributes of SpaceObject class 
 * @author Anali Bailey
 * @version 1.0
*/
class RocketBody extends SpaceObject{
    /** This is a constructor for RocketBody that calls the overriden constructor from SpaceObject
     * @param row A type of String Array that sets the retrieves the data from said "location", the value in parenthesis, in the csv */
    public RocketBody(String[] row){
        super(row);
    }
    /** Creates a LinkedList for the space objects only labeled as "rocket body" by checking if the keyword matches to the space object
     * @param csvlinkedList the full LinkedList retrieved from the CSVFileReader which includes all data for space objects
     * @return A LinkedList loaded with all instances that are only labeled as "rocket body"
     */
    public static LinkedList<RocketBody> rocketbodyObjectInformation(LinkedList<String[]> csvlinkedList){ 
        LinkedList<RocketBody> rocketbodyObjectsList = new LinkedList<>();
        for(int i = 0; i < csvlinkedList.size(); i++){
            String[] row =  csvlinkedList.get(i);
            if(row[5].equals("ROCKET BODY")){
                rocketbodyObjectsList.add(new RocketBody(row));
            }
        }
        return rocketbodyObjectsList;
    }
}

/** This class represents the space object labeled "Payload" and inherits all attributes of SpaceObject class 
 * @author Anali Bailey
 * @version 1.0
*/
class Payload extends SpaceObject{
    /** This is a constructor for Payload that calls the overriden constructor from SpaceObject
     * @param row A type of String Array that sets the retrieves the data from said "location", the value in parenthesis, in the csv */
    public Payload(String[] row){
        super(row);
    }
    /** Creates a LinkedList for the space objects only labeled as "payload" by checking if the keyword matches to the space object
     * @param csvlinkedList the full LinkedList retrieved from the CSVFileReader which includes all data for space objects
     * @return A LinkedList loaded with all instances that are only labeled as "payload"
     */
    public static LinkedList<Payload> payloadObjectInformation(LinkedList<String[]> csvlinkedList){ 
        LinkedList<Payload> payloadObjectsList = new LinkedList<>();
        for(int i = 0; i < csvlinkedList.size(); i++){
            String[] row =  csvlinkedList.get(i);
            if(row[5].equals("PAYLOAD")){
                payloadObjectsList.add(new Payload(row));
            }
        }
        return payloadObjectsList;
    }
}

/** This class represents the space object labeled "Unknown" and inherits all attributes of SpaceObject class 
 * @author Anali Bailey
 * @version 1.0
*/
class Unknown extends SpaceObject{
    /** This is a constructor for Unknown that calls the overriden constructor from SpaceObject
     * @param row A type of String Array that sets the retrieves the data from said "location", the value in parenthesis, in the csv */
    public Unknown(String[] row){
        super(row);
    }
    /** Creates a LinkedList for the space objects only labeled as "unknown" by checking if the keyword matches to the space object
     * @param csvlinkedList the full LinkedList retrieved from the CSVFileReader which includes all data for space objects
     * @return A LinkedList loaded with all instances that are only labeled as "unknown"
     */
    public static LinkedList<Unknown> unknownObjectInformation(LinkedList<String[]> csvlinkedList){ 
        LinkedList<Unknown> unknownObjectsList = new LinkedList<>();
        for(int i = 0; i < csvlinkedList.size(); i++){
            String[] row =  csvlinkedList.get(i);
            if(row[5].equals("UNKNOWN")){
                unknownObjectsList.add(new Unknown(row));
            }
        }
        return unknownObjectsList;
    }
}
