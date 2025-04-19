package cs3331System;

import java.util.HashMap;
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
        FileWriter myWriter = new FileWriter("InOrbitFile.txt",true);

        Debris[] inOrbitDebris = new Debris[debrisObjectList.size()];
        int inOrbitCount = 0;
        Debris[] outOfOrbitDebris = new Debris[debrisObjectList.size()];
        int outOfOrbitCount = 0;

        String[] stillInOrbit = new String[debrisObjectList.size()];
        String[] debrisRiskArr = new String[debrisObjectList.size()];
        
        String stillInOrbit;
    
        for(int i = 0; i < debrisObjectsList.size(); i++){
            Debris debris = debrisObjectsList.get(i);
            //System.out.println(debris);
            if (!debris.orbit_type.equals("Unknown Orbit Category") && debris.longtitude !=0 && debris.days_old < 15000 && debris.conjunction_count >= 1){ //days_old = conjunction_count
                stillInOrbit = "TRUE";
                inOrbitDebris[inOrbitCount] = debris;
                inOrbitCount++;

            }else if(debris.orbit_type.equals("Unknown Orbit Category") && debris.longtitude == 0 && debris.days_old > 15000 && debris.conjunction_count ==0){
                System.out.println("The debrid is out of orbit.");
                stillInOrbit = "FALSE;
                outOfOrbitDebris[outOfOrbitCount] = debris;
                outOfOrbitCount++;
            }
            stillInOrbit[i]=stillInOrbit;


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
            //System.out.println(debrisRisk);

        }   
        //write to text file
        myWriter.write("In Orbit debris count: "+ inOrbitDebrisCount +"\n");
        myWriter.write("Exited debris count: "+ outOfOrbitDebrisCount +"\n");
        myWriter.write("Exited debris information: \n");
        for(int i = 0; i < outOfOrbitDebris.length; i++){
            myWriter.write("["+ i+1 + "]"+ outOfOrbitDebris[i] + "\n");
        }
        myWriter.close();

        String inputFile = "rso_metrics.csv";
        String outputFile = "rso_metrics_modified.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
            int counter = 0;
            PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {

            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                // Add new column header
                if (isFirstLine) {
                    pw.println(line + ",still_in_orbit");
                    isFirstLine = false;
                }else{
                    pw.println(line + "," + stillInOrbit[i]);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        String inputFile = "rso_metrics.csv";
        String outputFile = "rso_metrics_modified.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
            int counter = 0;
            PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {

            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                // Add new column header
                if (isFirstLine) {
                    pw.println(line + ",risk_level");
                    isFirstLine = false;
                }else{
                    pw.println(line + "," + debrisRiskArr[i]);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }
}
