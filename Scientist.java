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

    // public void trackObjects(int menuOption){
    //     //System.out.println("Record ID, Satellite Name, Country, Orbit Type, Launch Year, Launch Site, Longitude, Avg. Longitude, Geohash, and Days Old.");
    //     //switch(menuOption){
    //     //    case 1:

    //     //Edited code for trackObjects method:
    //     // Change header to this -> public void trackObjects() throws IOException{
    //     LinkedList<String[]> csvlinkedList = CSVFileReader.csvReader();
    //     LinkedList<SpaceObject> spaceObject = new LinkedList<>();

    //     for(int i = 0; i < csvlinkedList.size(); i++){
    //         String[] row =  csvlinkedList.get(i);
    //         if(row[4].equals("LEO")){
    //             spaceObject.add(new SpaceObject(row));
    //         }
    //     }
    //     System.out.println(spaceObject.toString());
    // }
        public void trackObjects(int menuOption, LinkedList<RocketBody> rocketbodyObjectsList, LinkedList<Debris> debrisObjectsList,LinkedList<Payload> payloadObjectsList, LinkedList<Unknown> unknownObjectsList){
            switch (menuOption){
                case 1:                                     
                        for(int i = 0; i < rocketbodyObjectsList.size(); i++){
                            RocketBody rocketbody = rocketbodyObjectsList.get(i);
                            System.out.println(rocketbody);
                        }break;
                case 2:
                        for(int i = 0; i < debrisObjectsList.size(); i++){
                            Debris debris = debrisObjectsList.get(i);
                            System.out.println(debris);
                        }break;
                case 3: 
                        for(int i = 0; i < payloadObjectsList.size(); i++){
                            Payload payload = payloadObjectsList.get(i);
                            System.out.println(payload);
                        }break;
                case 4: 
                        for(int i = 0; i < unknownObjectsList.size(); i++){
                            Unknown unknown = unknownObjectsList.get(i);
                            System.out.println(unknown);
                        }break;
            }
        }
    
    //public void assessOrbitStatus(int menuOption){
    public void assessOrbitStatus(int menuOption,LinkedList<LeoObject> LeoObjectsList, LinkedList<Debris> debrisObjectsList){
            boolean stillInOrbit;
            if(menuOption == 0){
                for(int i = 0; i < unknownObjectsList.size(); i++){
                    Unknown unknown = unknownObjectsList.get(i);
                    System.out.println(unknown);
                }

            }else if(menuOption == 1){
                for(int i = 0; i < debrisObjectsList.size(); i++){
                    Debris debris = debrisObjectsList.get(i);
                    //System.out.println(debris);
                    if (!debris.orbit_type.equals("Unknown Orbit Category") && debris.longitude !=0 && debris.days_old < 15000 && debris.conjunction_count >= 1){
                        System.out.println("The debris is still in orbit.");
                        stillInOrbit = True;
                    }else if(debris.orbit_type.equals"Unknown Orbit Category") && debris.longitude == 0 && debris.days_old > 15000 && debris.conjunction_count ==0){
                        System.out.println("The debrid is out of orbit.");
                        stillInOrbit = False;
                    }
                    double orbitalDrift = debris.longitude - debris.avg_longitude;
                    String debrisRisk;
                    if (orbitalDrift > 50){
                        debrisRisk = "High";
                    }else if(orbitalDrift > 10 && orbitalDrift < 49 ){
                        debrisRisk = "Moderate Risk";
                    }else{
                        debrisRisk = "Low Risk";
                    }
                }
            }
        }
    }
