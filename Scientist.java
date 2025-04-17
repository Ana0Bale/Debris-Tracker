package cs3331System;

import java.io.IOException;
import java.util.LinkedList;

public class Scientist{ //implements GeneralMember ,TrackingSystem{
    public String name;
    public String department;

    public Scientist(String nameIn, String deptIn){
        this.name = nameIn;
        this.department = deptIn;
    }

    public void setName(String nameIn){
        this.name = nameIn;
    }
    public void setDepartment(String departmentIn){
        this.department = departmentIn;
    }
    public String getName(){
        return this.name;
    }
    public String getDepartment(){
        return this.department;
    }

    public void trackRocketBodyInSpace() throws IOException{
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        LinkedList<RocketBody> rocketbodyObjectsList = RocketBody.rocketbodyObjectInformation(objectsList);
        
        for(int i = 0; i < rocketbodyObjectsList.size(); i++){
            RocketBody rocketbody = rocketbodyObjectsList.get(i);
            System.out.println(rocketbody);
        }
    }

    public void trackDebrisInSpace() throws IOException{
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        LinkedList<Debris> debrisObjectsList = Debris.debrisObjectInformation(objectsList);
    
        for(int i = 0; i < debrisObjectsList.size(); i++){
            Debris debris = debrisObjectsList.get(i);
            System.out.println(debris);
        }
    }

    public void trackPayloadInSpace() throws IOException{
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        LinkedList<Payload> payloadObjectsList = Payload.payloadObjectInformation(objectsList);
        //LinkedList<Unknown> unknownObjectsList = Unknown.unknownObjectInformation(objectsList);
        for(int i = 0; i < payloadObjectsList.size(); i++){
            Payload payload = payloadObjectsList.get(i);
            System.out.println(payload);
        }
    }

    public void trackUnknownInSpace() throws IOException{
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        LinkedList<Unknown> unknownObjectsList = Unknown.unknownObjectInformation(objectsList);

        for(int i = 0; i < unknownObjectsList.size(); i++){
            Unknown unknown = unknownObjectsList.get(i);
            System.out.println(unknown);
        }
    }

    public void trackObjectsInLEO() throws IOException{
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        LinkedList<SpaceObject> spaceObject = new LinkedList<>();

        for(int i = 0; i < objectsList.size(); i++){
            String[] row =  objectsList.get(i);
            if(row[4].equals("LEO")){
                spaceObject.add(new SpaceObject(row));
            }
        }
        System.out.println(spaceObject.toString());
    }
    
    public void assessOrbitStatus() throws IOException{
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        LinkedList<Debris> debrisObjectsList = Debris.debrisObjectInformation(objectsList);

        boolean stillInOrbit;
    
        for(int i = 0; i < debrisObjectsList.size(); i++){
            Debris debris = debrisObjectsList.get(i);
            //System.out.println(debris);
            if (!debris.orbit_type.equals("Unknown Orbit Category") && debris.longtitude !=0 && debris.days_old < 15000 && debris.conjunction_count >= 1){ //days_old = conjunction_count
                stillInOrbit = true;
                System.out.println(stillInOrbit + ": The debris is still in orbit.");
            }else if(debris.orbit_type.equals("Unknown Orbit Category") && debris.longtitude == 0 && debris.days_old > 15000 && debris.conjunction_count ==0){
                System.out.println("The debrid is out of orbit.");
                stillInOrbit = false;
            }

            double orbitalDrift = debris.longtitude - debris.avg_longtitude;
            String debrisRisk;

            if (orbitalDrift > 50){
                debrisRisk = "High";
            }else if(orbitalDrift > 10 && orbitalDrift < 49 ){
                debrisRisk = "Moderate Risk";
            }else{
                debrisRisk = "Low Risk";
            }
            System.out.println(debrisRisk);
        }       
    }
}
