//package cs3331System;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.LinkedList;

import org.junit.jupiter.api.AfterEach;

public class projectTestFile{
    private 

    @BeforeEach

    @Test
    void testUnpopulatedCSV() throws IOException{
        String[] headerRow = {"record_id","satellite_name","country","orbit_type","object_type","launch_year","longtitude","avg_longtitude","geohash","days_old","conjunction_count"};
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        LinkedList<Debris> debrisObjectsList = Debris.debrisObjectInformation(objectsList, headerRow);
        assertEquals(0, debrisObjectsList.size());
    }

    @AfterEach
    void tearDown(){
        //Do work
    }

}