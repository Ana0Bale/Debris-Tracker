package cs3331System;

import java.io.IOException;
/** This class is a custom exception thrown in the beginnings of running the simulation
 * @author Anali Bailey
 * @version 1.0
 */
public class UIDisplayException extends IOException{
    /**
     * Contructs an exception that is thrown when there is an error during displaying the menu options and data
     * @param alert
     */
    public UIDisplayException(String alert){
        super(alert);
    }
}