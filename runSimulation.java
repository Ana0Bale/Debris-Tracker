package cs3331System;

import java.io.IOException;
//import java.util.Arrays;
//import java.util.LinkedList;

public class runSimulation{
    public static void main(String [] args) throws IOException{
        //LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        //LinkedList<RocketBody> rocketbodyObjectsList = RocketBody.rocketbodyObjectInformation(objectsList);
        //LinkedList<Debris> debrisObjectsList = Debris.debrisObjectInformation(objectsList);
        //LinkedList<Payload> payloadObjectsList = Payload.payloadObjectInformation(objectsList);
        //LinkedList<Unknown> unknownObjectsList = Unknown.unknownObjectInformation(objectsList);


        MenuPopup menu = new MenuPopup();
        menu.printMenu();

        //This was just to help me see if TrackObjects worked 
        //Scientist scientist = new Scientist(null, null);
        //scientist.trackObjectsInLEO();
        //scientist.assessOrbitStatus();
    }
}