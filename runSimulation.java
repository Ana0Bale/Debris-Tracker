package cs3331System;

import java.io.IOException;
//import java.util.Arrays;
import java.util.LinkedList;

public class runSimulation{
    public static void main(String [] args) throws IOException{
        LinkedList<String[]> objectsList = CSVFileReader.csvReader();
        LinkedList<RocketBody> rocketbodyObjectsList = RocketBody.rocketbodyObjectInformation(objectsList);
        LinkedList<Debris> debrisObjectsList = Debris.debrisObjectInformation(objectsList);
        LinkedList<Payload> payloadObjectsList = Payload.payloadObjectInformation(objectsList);
        LinkedList<Unknown> unknownObjectsList = Unknown.unknownObjectInformation(objectsList);
        LinkedList<LeoObject> LeoObjectsList = LeoObject.leoObjectInformation(objectsList);

        MenuPopup menu = new MenuPopup(rocketbodyObjectsList, debrisObjectsList, payloadObjectsList, unknownObjectsList, LeoObjectsList);
        menu.printMenu();

        //String filePath = "C:/Users/baile/OneDrive/CS3331/rso_metrics.csv";

        /* 
        try {
            LinkedList<String[]> objectsList = CSVFileReader.csvReader();
            LinkedList<RocketBody> rocketbodyObjectsList = RocketBody.rocketbodyObjectInformation(objectsList);

            for(int i = 0; i < rocketbodyObjectsList.size(); i++){
                RocketBody rocketbody = rocketbodyObjectsList.get(i);
                System.out.println(rocketbody);
            }
        } catch (IOException e) {
            System.out.println("ERRROOORRRRRR!!!!!");
        }
        */
    }
}
