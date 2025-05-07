package cs3331System;

import java.util.HashMap;
import java.util.Scanner;

/**This class serves as an authenticator to be called before letting a user access the functionalities of an Scientist, Administrator, PolicyMaker, or SpaceRepresentative.
 * @author Mia Villela
 */
public class AuthenticateUser {
    /**Creates an instance of the AuthenticateUser class. */
    public AuthenticateUser(){};

    /**Checks that the inputted username, password, and type of account, match the data in the hashmap containing all user information.
     * If the data matches, the object found will be returned.
     * @param memberMapIn The hashmap containing all user accounts and objects.
     * @return The object found or null.
     */
    public static GeneralMember authenticateUser(HashMap<String,GeneralMember> memberMapIn, String correctObjectType){
        Scanner userInput = new Scanner(System.in);
        System.out.println("Please enter the username: ");
        String usernameInput = userInput.next();
        System.out.println("Please enter the password: ");
        String passwordInput = userInput.next();
        System.out.println("Please enter the type of account: ('scientist','administrator','spacerepresentative','policymaker')");
        String typeInput = userInput.next();

        GeneralMember currentTemp = memberMapIn.get(usernameInput);

        if(memberMapIn.containsKey(usernameInput) && currentTemp.getMemberPassword().equals(passwordInput) && typeInput.equals(currentTemp.getMemberType()) && currentTemp.getMemberType().equalsIgnoreCase(correctObjectType)){
            return currentTemp;
        }
        return null;

    }
    
}
