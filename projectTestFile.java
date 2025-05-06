package cs3331System;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.LinkedList;

import org.junit.jupiter.api.AfterEach;

public class projectTestFile{
    private 

    @BeforeEach
    void setUp(){
        System.out.println("Setup: initializing reference of the Space System.");
    }

    @Test
    void testUnpopulatedList() throws IOException{
        String[] headerRow = {"record_id","satellite_name","country","orbit_type","object_type","launch_year","longtitude","avg_longtitude","geohash","days_old","conjunction_count"};
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        LinkedList<Debris> debrisObjectsList = Debris.debrisObjectInformation(objectsList, headerRow);
        assertEquals(0, debrisObjectsList.size(), "We expect Debris LinkedLIst size to be 0.");
    }
    @Test
    void testpopulatedList() throws IOException{
        String[] headerRow = {"record_id","satellite_name","country","orbit_type","object_type","launch_year","longtitude","avg_longtitude","geohash","days_old","conjunction_count"};
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        objectsList.add(new String[]{"11562","Sputnik-1","RUS","LEO","ROCKET BODY","1957","30.0913","-12.123","12.204, 12.123","100","5"});
        LinkedList<Debris> debrisObjectsList = Debris.debrisObjectInformation(objectsList, headerRow);
        assertEquals(1, debrisObjectsList.size(), "We expect Debris LinkedList size to be 1.");
    }
    @Test
    void testProperUsernameStorage() {
        Scientist scientist = new Scientist("anaBanana", "Banana","Anali","scientist");
        assertEquals("anaBanana", scientist.getMemberUsername(), "The username should be stored properly.");
        SpaceRepresentative spaceRepresentative = new SpaceRepresentative("mia09", "password","Mia","spacerepresentative");
        assertEquals("mia09", spaceRepresentative.getMemberUsername(), "The username should be stored properly.");
    }
    @Test
    void testProperLongTermAnalysis() throws IOException{
        String[] headerRow = {"record_id","satellite_name","country","orbit_type","object_type","launch_year","longtitude","avg_longtitude","geohash","days_old","conjunction_count"};
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        objectsList.add(new String[]{"11562","Sputnik-1","RUS","LEO","ROCKET BODY","1957","30.0913","-12.123","12.204, 12.123","100","5"});
        objectsList.add(new String[]{"11562","Sputnik-1","RUS","LEO","ROCKET BODY","1957","30.0913","-12.123","12.204, 12.123","700","5"});
        objectsList.add(new String[]{"11562","Sputnik-1","RUS","LEO","ROCKET BODY","1957","30.0913","-12.123","12.204, 12.123","700","0"});
        LinkedList<LEO> leoObjectsList = LEO.leoObjectInformation(objectsList, headerRow);

        int counter = 0;

        for(int i = 0; i < leoObjectsList.size(); i++){
            LEO leo = leoObjectsList.get(i); 
            if(leo.days_old > 200 && leo.conjunction_count > 0){
                counter++;
            }
        }
        assertEquals(1, counter, "Only one space object in LEO that follows long term impact condition.");
    }
    @Test
    void testProperLimitsHandling() throws IOException{
        int lowerlim = 12;
        int upperlim = 40;
        int counter = 0;
        String[] headerRow = {"record_id","satellite_name","country","orbit_type","object_type","launch_year","longtitude","avg_longtitude","geohash","days_old","conjunction_count"};
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        objectsList.add(new String[]{"11562","Sputnik-1","RUS","LEO","ROCKET BODY","1957","12.0913","-12.123","12.204, 12.123","100","0"});
        objectsList.add(new String[]{"03481","Explorer","USA","LEO","ROCKET BODY","1958","30.1903","-12.123","12.204, 12.123","700","1"});
        objectsList.add(new String[]{"93456","Azur","GER","LEO","ROCKET BODY","1969","79.0121","-12.123","12.204, 12.123","700","0"});
        LinkedList<LEO> leoObjectsList = LEO.leoObjectInformation(objectsList, headerRow);

        for(int i = 0; i < objectsList.size(); i++){
            LEO leo = leoObjectsList.get(i); 
            Double listLongitude = leo.longtitude;
            if(listLongitude >= lowerlim && listLongitude <= upperlim){
                counter++;
            }
        }
        assertEquals(2, counter, "Two space objects should fall within the given limit values.");
    }

    @AfterEach
    void tearDown(){
        System.out.println("Teardown: finalizing reference of the Space System.");
    }

}