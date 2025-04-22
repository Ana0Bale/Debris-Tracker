package cs3331System;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
import java.util.LinkedList;

/** This class is in charge of interpreting the data within a csv file 
 * @author Anali Bailey
 * @version 1.0 */
public class CSVFileReader{
    /** Constructor for CSVFileReader */
    public CSVFileReader(){

    }
    /** The file path of where the csv file is located */
    public static String filePath = "C:/Users/baile/OneDrive/CS3331/rso_metrics.csv"; 
    /** Interprets the data within a csv file by reading it, ignoring the first row, and storing every row within a LinkedList of String Array
     * @return  a loaded LinkedList of the data in the csv without including the first row
     * @throws IOException to handle any errors occuring whiling reading or accessing the file 
     */
    public static LinkedList <String[]> csvReader() throws IOException{
    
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