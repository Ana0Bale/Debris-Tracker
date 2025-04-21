package cs3331System;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
//import java.util.ArrayLinkedList;
import java.util.LinkedList;

/** 
 * This class reads the CSV file named rso_metrics and creates a linked list holding each line of the file that will be accessed in other classes.
 * @author Anali Bailey. */
public class CSVFileReader{
    /** The filepath or file read in this class. */
    public static String filePath = "C:/Users/baile/OneDrive/CS3331/rso_metrics.csv"; 

    /** Creates and returns a linked list containing each line of the CSV file.
     * @return the linked list with all objects' data. */
    public static LinkedList <String[]> csvReader() throws IOException{
        //return SpaceObject;
        LinkedList<String[]> objectsList = new LinkedList<>(); 
        //String filePath = "C:/Users/baile/OneDrive/CS3331/rso_metrics.csv";
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String currLine;
        boolean firstcol = true;
        while((currLine = br.readLine()) != null){
            String[] content = currLine.split(",");
            if(firstcol){
                firstcol = false;
                continue;
            }
            else{
                objectsList.add(content);
            }
        }
        br.close();
        return objectsList;
    }
}
