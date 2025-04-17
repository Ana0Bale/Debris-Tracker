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

public class SpaceObject{
    String record_id;
    String satellite_name;
    String country;
    String orbit_type;
    String object_type;
    int launch_year;
    double longtitude;
    double avg_longtitude;
    String geohash;
    int days_old;

    public SpaceObject(String record_id, String satellite_name, String country, String orbit_type,String object_type,int launch_year,
                        double longtitude, double avg_longtitude, String geohash, int days_old){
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
    }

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
    }

    @Override
    public String toString(){
        return "Record ID: "+record_id + ", Satellite Name: " + satellite_name + ", Country: " + country +  ", Orbit Type: " + orbit_type +", Object Type: " + object_type + ", Launch Year: " + launch_year + ", Longtitude: " + longtitude +", Average Longtitude: " + avg_longtitude +", Geohash: "+ geohash + ", Days Old: " + days_old + "\n";
    }
}

class Debris extends SpaceObject{
    public Debris(String[] row){
        super(row);
    }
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

class RocketBody extends SpaceObject{
    public RocketBody(String[] row){
        super(row);
    }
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

class Payload extends SpaceObject{
    public Payload(String[] row){
        super(row);
    }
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

class Unknown extends SpaceObject{
    public Unknown(String[] row){
        super(row);
    }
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
//remove if does not work
class LeoObject extends SpaceObject{
    public LeoObject(String[] row){
        super(row);
    }
    public static LinkedList<LeoObject> LeoObjectInformation(LinkedList<String[]> csvlinkedList){ 
        LinkedList<LeoObject> LeoObjectsList = new LinkedList<>();
        for(int i = 0; i < csvlinkedList.size(); i++){
            String[] row =  csvlinkedList.get(i);
            if(row[4].equals("LEO")){
                LeoObjectsList.add(new LeoObject(row));
            }
        }
        return LeoObjectsList;
    }
}
