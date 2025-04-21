//read csv file, store in list or array
//THEN within each class, go through list/array and identify objects using "object_type" 
//store comparable object types within class

package cs3331System;

import java.util.LinkedList;

//import java.io.BufferedReader;
//import java.io.FileNotFoundException;
//import java.io.FileReader;
//import java.io.IOException;
//import java.util.ArrayList;

/** This class creates a linked list for every type of space object from the orginial linked list containing all CSV data.
 * @author Anali Bailey */
public class SpaceObject{
    /** The record identification number of the space object. */
    String record_id;
    /** The name of the space object. */
    String satellite_name;
    /** The country the space object belongs to. */
    String country;
    /** The orbit type of the space object. */
    String orbit_type;
    /** The type of space object (e.g., RocketBody, Debris, Payload, Unknown). */
    String object_type;
    /** The launch year of the space object. */
    int launch_year;
    /** The longitude of the space object. */
    double longtitude;
    /** The average longtitude of the space object. */
    double avg_longtitude;
    /** The geohash of the space object. */
    String geohash;
    /** The number of days old the object is. */
    int days_old;
    /** The conjunction count of the space object. */
    int conjunction_count; //added

    /** Creates a space object with the parameters provided. */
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

    /** Creates a space object with a string array that holds the data. */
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

    @Override
    /** Formats the space object information. */
    public String toString(){
        return "Record ID: "+record_id + ", Satellite Name: " + satellite_name + ", Country: " + country +  ", Orbit Type: " + orbit_type +", Object Type: " + object_type + ", Launch Year: " + launch_year + ", Longtitude: " + longtitude +", Average Longtitude: " + avg_longtitude +", Geohash: "+ geohash + ", Days Old: " + days_old + ", Conjunction Count: " + conjunction_count +"\n";
    }
}

/** 
 * This class creates a linked list of Debris objects by extracting all Debris data from the CSV linked list and calling a constructor from SpaceObject.
 * @author Anali Bailey */
class Debris extends SpaceObject{
    /** Calls the SpaceObject contructor using a string array to create an object. */
    public Debris(String[] row){
        super(row);
    }
    /** Extracts the Debris data from the CSV linked list and creates a linked list of all Debris objects. */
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

/** 
 * This class creates a linked list of RocketBody objects by extracting all RocketBody data from the CSV linked list and calling a constructor from SpaceObject.
 * @author Anali Bailey */
class RocketBody extends SpaceObject{
    /** Calls the SpaceObject contructor using a string array to create an object. */
    public RocketBody(String[] row){
        super(row);
    }
    /** Extracts the RocketBody data from the CSV linked list and creates a linked list of all RocketBody objects. */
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

/** 
 * This class creates a linked list of Payload objects by extracting all Payload data from the CSV linked list and calling a constructor from SpaceObject.
 * @author Anali Bailey */
class Payload extends SpaceObject{
    /** Calls the SpaceObject contructor using a string array to create an object. */
    public Payload(String[] row){
        super(row);
    }
    /** Extracts the Payload data from the CSV linked list and creates a linked list of all Payload objects. */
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

/** 
 * This class creates a linked list of Unknown objects by extracting all Unknown data from the CSV linked list and calling a constructor from SpaceObject.
 * @author Anali Bailey */
class Unknown extends SpaceObject{
    /** Calls the SpaceObject contructor using a string array to create an object. */
    public Unknown(String[] row){
        super(row);
    }
    /** Extracts the Unknown data from the CSV linked list and creates a linked list of all Unknown objects. */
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
