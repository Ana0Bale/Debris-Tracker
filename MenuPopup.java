package cs3331System;
import java.io.IOException;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;
//import java.io.IOException;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** This class is in charge of displaying a user-friendly, interactive menu that displays the programs functionality and options
 * @author Anali Bailey
 * @version 1.0 */
public class MenuPopup{
    /** Constructor for MenuPopup */
    public MenuPopup(){

    }
    
    /** 
     * Gather the currents date and time and formats it as a string that will serve to log activities in a file.
     * @return The current date and time. */
    public static String currentDatetime(){
        DateTimeFormatter datetimeFormat = DateTimeFormatter.ofPattern("[yyyy-MM-dd HH:mm:ss]");
        String dateAndTime = LocalDateTime.now().format(datetimeFormat);
        return dateAndTime;
    }
    
    /** Prints out a series of menus based off of user-input and retrieves necessary information from specific classes
     * @throws IOException to catch any possible errors from interpreting data from the user or other classes */
    public void printMenu() throws IOException{ 
        FileWriter myWriter = new FileWriter("LogFile.txt",true);
        Scanner input = new Scanner(System.in);

        HashMap<String, GeneralMember> memberMap = new HashMap<>();

        Administrator admin1 = new Administrator("Admin1","password123","Sarah","administrator");
        memberMap.put(admin1.getMemberUsername(),admin1);    
        admin1.writeMemberInfoToFile(memberMap);

        int mainMenuChoice;
        String userInput;
        int ScChoice, ScChoice1, ScChoice2;
        int SpRepChoice;
        int PolChoice;
        int AdminChoice;

        AuthenticateUser newAuthenticator = new AuthenticateUser();
            do{
                boolean startMenu = false;
                userInput = "";
                mainMenuChoice = -1;
                while(!startMenu){
                    System.out.println("**********************************");
                    System.out.println("Welcome To The Main Menu");
                    System.out.println("**********************************");
                    System.out.println("Enter A Value For An\nAction You Wish To Execute");
                    System.out.println("**********************************");
        
                    System.out.println("|1. Scientist");
                    System.out.println("|2. Space Agency Representative");
                    System.out.println("|3. Policymaker");
                    System.out.println("|4. Administrator");
                    System.out.println("|5. Exit");
                    System.out.println("**********************************");
                    userInput = input.next();
                    try{   
                        mainMenuChoice = Integer.parseInt(userInput);
                        startMenu = true;

                    }catch(NumberFormatException e){
                        System.out.println("Not a valid menu option. Try again.");
                    }
                }

                switch(mainMenuChoice){
                    case 1:
                        Scientist scientist = (Scientist)AuthenticateUser.authenticateUser(memberMap,"scientist");
                        if(scientist!=null){ 
                            String dateAndTime = currentDatetime();
                            myWriter.write("["+dateAndTime+"] "+ scientist.getMemberType() +" " +scientist.getMemberUsername() +" succesfully logged in.\n");
                            //myWriter.close();   
                            do{
                                startMenu = false;
                                ScChoice = -1;
                                while(!startMenu){
                                    System.out.println("**********************************");
                                    System.out.println("Scientist");
                                    System.out.println("**********************************");
                                    System.out.println("Enter A Value For An\nAction You Wish To Execute");
                                    System.out.println("**********************************");
            
                                    System.out.println("|1. Track Objects in Space");
                                    System.out.println("|2. Assess Orbit Status");
                                    System.out.println("|3. Back");
                                    userInput = input.next();
                                    try{   
                                        ScChoice = Integer.parseInt(userInput);
                                        startMenu = true;
                    
                                    }catch(NumberFormatException e){
                                        System.out.println("Not a valid menu option. Try again.");
                                    }
                                }
                                switch (ScChoice) {
                                    case 1:
                                        do{
                                            startMenu = false;
                                            ScChoice1 = -1;
                                            while(!startMenu){
                                                System.out.println("**********************************");
                                                System.out.println("Track Objects in Space");
                                                System.out.println("**********************************");
                                                System.out.println("Enter A Value For An\nAction You Wish To Execute");
                                                System.out.println("**********************************");
            
                                                System.out.println("|1. Rocket Body");
                                                System.out.println("|2. Debris");
                                                System.out.println("|3. Payload");
                                                System.out.println("|4. Unknown");
                                                System.out.println("|5. Back");
                                                userInput = input.next();
                                                try{   
                                                    ScChoice1 = Integer.parseInt(userInput);
                                                    startMenu = true;
                                
                                                }catch(NumberFormatException e){
                                                    System.out.println("Not a valid menu option. Try again.");
                                                }
                                            }
                                            if(ScChoice1 == 1){
                                                scientist.trackRocketBodyInSpace();
                                            }
                                            else if(ScChoice1 == 2){
                                                scientist.trackDebrisInSpace();
                                            }
                                            else if(ScChoice1 == 3){
                                                scientist.trackPayloadInSpace();
                                            }
                                            else if(ScChoice1 == 4){
                                                scientist.trackUnknownInSpace();
                                            }
                                        }while(ScChoice1 != 5);
                                    break;
                                    case 2:
                                        do{
                                            startMenu = false;
                                            ScChoice2 = -1;
                                            while(!startMenu){
                                                System.out.println("**********************************");
                                                System.out.println("Assess Orbit Status");
                                                System.out.println("**********************************");
                                                System.out.println("Enter A Value For An\nAction You Wish To Execute");
                                                System.out.println("**********************************");
            
                                                System.out.println("|1. Track Objects in LEO");
                                                System.out.println("|2. Assess if Debris is Still in Orbit");
                                                System.out.println("|3. Back");
                                                userInput = input.next();
                                                try{   
                                                    ScChoice2 = Integer.parseInt(userInput);
                                                    startMenu = true;
                                
                                                }catch(NumberFormatException e){
                                                    System.out.println("Not a valid menu option. Try again.");
                                                }
                                            }
                                            if(ScChoice2 == 1){
                                                scientist.trackObjectsInLEO();
                                            }
                                            else if(ScChoice2 == 2){
                                                scientist.assessOrbitStatus();
                                            }
                                        }while(ScChoice2 != 3);
                                    break;
                                }
                            }while(ScChoice != 3);
                        }else{
                            System.out.println("The system could not authenticate the user. Please try again.");
                            break;
                        }
                    break;
                    case 2:
                        SpaceRepresentative SpaceRep = (SpaceRepresentative)AuthenticateUser.authenticateUser(memberMap,"spacerepresentative");
                        if(SpaceRep!=null){
                            String dateAndTime = currentDatetime();
                            myWriter.write("["+dateAndTime+"] "+ SpaceRep.getMemberType() +" " +SpaceRep.getMemberUsername() +" succesfully logged in.\n");
                            //myWriter.close();
                            do{
                                startMenu = false;
                                SpRepChoice = -1;
                                while(!startMenu){
                                    System.out.println("**********************************");
                                    System.out.println("Space Agency Representative");
                                    System.out.println("**********************************");
                                    System.out.println("Enter A Value For An\nAction You Wish To Execute");
                                    System.out.println("**********************************");
            
                                    System.out.println("|1. Analyze Long-Term Impact");
                                    System.out.println("|2. Generate Density Reports");
                                    System.out.println("|3. Back");
                                    userInput = input.next();
                                    try{   
                                        SpRepChoice = Integer.parseInt(userInput);
                                        startMenu = true;
                    
                                    }catch(NumberFormatException e){
                                        System.out.println("Not a valid menu option. Try again.");
                                    }
                                }
                                if(SpRepChoice == 1){
                                    SpaceRep.longTermImpact();
                                }
                                else if(SpRepChoice == 2){
                                    SpaceRep.debrisDensityReport();
                                }
                            }while(SpRepChoice != 3);
                        }else{
                            System.out.println("The system could not authenticate the user. Please try again.");
                            break;
                        }
                    break;
                    case 3:
                        PolicyMaker currentPolMaker = (PolicyMaker)AuthenticateUser.authenticateUser(memberMap,"policymaker");
                        if(currentPolMaker!=null){
                            String dateAndTime = currentDatetime();
                            myWriter.write("["+dateAndTime+"] "+ currentPolMaker.getMemberType() +" " +currentPolMaker.getMemberUsername() +" succesfully logged in.\n");
                            //myWriter.close();
                            do{
                                startMenu = false;
                                PolChoice = -1;
                                while(!startMenu){
                                    System.out.println("**********************************");
                                    System.out.println("Policymaker");
                                    System.out.println("**********************************");
                                    System.out.println("Enter A Value For An\nAction You Wish To Execute");
                                    System.out.println("**********************************");
            
                                    System.out.println("|1. Review Reports on Debris Impact");
                                    System.out.println("|2. Assess Risk Levels for Future Space Missions");
                                    System.out.println("|3. Back");
                                    userInput = input.next();
                                    try{   
                                        PolChoice = Integer.parseInt(userInput);
                                        startMenu = true;
                    
                                    }catch(NumberFormatException e){
                                        System.out.println("Not a valid menu option. Try again.");
                                    }
                                }
                            }while(PolChoice != 3);
                        }else{
                            System.out.println("The system could not authenticate the user. Please try again.");
                            break;   
                        }
                    break;
                    case 4:
                        Administrator admin = (Administrator)AuthenticateUser.authenticateUser(memberMap,"administrator");
                        if(admin!=null){
                            String dateAndTime = currentDatetime();
                            myWriter.write("["+dateAndTime+"] "+ admin.getMemberType() +" " +admin.getMemberUsername() +" succesfully logged in.\n");
                            //myWriter.close();
                            do{
                                startMenu = false;
                                AdminChoice = -1;
                                while(!startMenu){
                                    System.out.println("**********************************");
                                    System.out.println("Administrator");
                                    System.out.println("**********************************");
                                    System.out.println("Enter A Value For An\nAction You Wish To Execute");
                                    System.out.println("**********************************");
            
                                    System.out.println("|1. Create User");
                                    System.out.println("|2. Manage User");
                                    System.out.println("|3. Delete User");
                                    System.out.println("|4. Back");
                                    userInput = input.next();
                                    try{   
                                        AdminChoice = Integer.parseInt(userInput);
                                        startMenu = true;
                    
                                    }catch(NumberFormatException e){
                                        System.out.println("Not a valid menu option. Try again.");
                                    }
                                    if (AdminChoice == 1){
                                        System.out.println("before");
                                        for (Map.Entry<String, GeneralMember> entry : memberMap.entrySet()){
                                            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
                                        }
                                        admin.createUser(memberMap);
                                        System.out.println("after");
                                        for (Map.Entry<String, GeneralMember> entry : memberMap.entrySet()){
                                            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
                                        }
                                        //idCounter++;
                                    }
                                    else if (AdminChoice == 2){
                                        System.out.println("before");
                                        for (Map.Entry<String, GeneralMember> entry : memberMap.entrySet()){
                                            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
                                        }
                                        admin.manageUser(memberMap);
                                        System.out.println("after");
                                        for (Map.Entry<String, GeneralMember> entry : memberMap.entrySet()){
                                            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
                                        }
                                    }
                                    else if (AdminChoice == 3){
                                        System.out.println("before");
                                        for (Map.Entry<String, GeneralMember> entry : memberMap.entrySet()){
                                            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
                                        }
                                        admin.deleteUser(memberMap);
                                        System.out.println("after");
                                        for (Map.Entry<String, GeneralMember> entry : memberMap.entrySet()){
                                            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
                                        }
                                    }

                                }

                            }while(AdminChoice != 4);
                        }
                        else{
                             System.out.println("The system could not authenticate the user. Please try again.");
                             break;
                        }
                    break;
                }
            } while(mainMenuChoice != 5);
            
            //FileWriter myWriter = new FileWriter("LogFile.txt",true);
            String dateAndTime = currentDatetime();
            myWriter.write("["+ dateAndTime+"] The session has ended.\n");
            myWriter.close();
            input.close(); 
    }
}
