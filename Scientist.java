public class Scientist implements GeneralMember ,TrackingSystem{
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

    public void trackObjects(int menuOption){
        //System.out.println("Record ID, Satellite Name, Country, Orbit Type, Launch Year, Launch Site, Longitude, Avg. Longitude, Geohash, and Days Old.");
        //switch(menuOption){
        //    case 1:

        //Edited code for trackObjects method:
        // Change header to this -> public void trackObjects() throws IOException{
        LinkedList<String[]> csvlinkedList = CSVFileReader.csvReader();
        LinkedList<SpaceObject> spaceObject = new LinkedList<>();

        for(int i = 0; i < csvlinkedList.size(); i++){
            String[] row =  csvlinkedList.get(i);
            if(row[4].equals("LEO")){
                spaceObject.add(new SpaceObject(row));
            }
        }
        System.out.println(spaceObject.toString());
    }
    
    public void assessOrbitStatus(int menuOption){
        if(menuOption == 0){
            System.out.println("Satellites in LEO");
        }
        // }else if(menuOption == 1){
        //     if (!orbitType.equals("Unknown Orbit Category") && longitude!=0 && daysOld < 15000 && conjunctionCount >= 1){
        //         System.out.println("The debris is still in orbit.");
        //     }else if(orbitType.equals"Unknown Orbit Category") && longitude == 0 && daysOld > 15000 && conjunctionCount ==0){
        //         System.out.println("The debrid is out of orbit.");
        //     }
        //     double orbitalDrift = longitude - avgLongitude;
        //     String debrisRisk;
        //     if (orbitalDrift > 50){
        //         debrisRisk = "High";
        //     }else if(orbitalDrift > 10 && orbitalDrift < 49 ){
        //         debrisRisk = "Moderate Risk";
        //     }else{
        //         debrisRisk = "Low Risk";
        //     }
        // }

    }
}
