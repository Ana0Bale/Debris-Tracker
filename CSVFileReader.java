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
    /** Interprets the data within a csv file by reading it, ignoring the first row, and storing every row within a LinkedList of String Array
     * @return  a loaded LinkedList of the data in the csv without including the first row
     * @throws IOException to handle any errors occuring whiling reading or accessing the file 
     */
    public static LinkedList <String[]> csvReader()throws IOException{
        LinkedList<String[]> objectsList = new LinkedList<>(); 

        BufferedReader br = new BufferedReader(new FileReader("rso_metrics_columns_jumbled.csv"));
        String currLine;

        try {
            while((currLine = br.readLine()) != null){
                currLine = currLine.replace("\uFEFF", "");
                String[] content = currLine.split(",");
                objectsList.add(content);
            }
        } catch (IOException e) {
            System.out.println("The file is not being read properly.");
        }
        br.close();
        return objectsList;
    }
}