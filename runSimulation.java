package cs3331System;

import java.io.IOException;

/** This class serves as the "core" to the program since it's where the main method is; all functionalities are run here
 * @author Anali Bailey
 * @version 1.0 */
public class runSimulation{
    /** constructor for runSimulation */
    public runSimulation(){

    }
    /** Accesses and displays the main menu which ultimately allows the user to use all assets of what the program is
     * @param args command line argument array
     * @throws UIDisplayException handles any possible errors from user input or other classses */
    public static void main(String [] args) throws UIDisplayException{
        MenuPopup menu = new MenuPopup();
        try {
            menu.printMenu();
        } catch (IOException e) {
            throw new UIDisplayException("Error displaying User-Interface: necessary resources did not load");
        }
        //This was just to help me see if TrackObjects worked 
        //Scientist scientist = new Scientist(null, null);
        //scientist.trackObjectsInLEO();
        //scientist.assessOrbitStatus();
    }
}