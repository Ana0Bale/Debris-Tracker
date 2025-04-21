package cs3331System;

import java.io.IOException;
//import java.util.LinkedList;
//import java.io.BufferedReader;
//import java.io.FileNotFoundException;
//import java.io.FileReader;
//import java.io.IOException;
//import java.util.ArrayList;
import java.util.Scanner;

/** 
 * This class serves as an interactive menu that provides the relevant functionality for a Scientist, Administrator, PolicyMaker, SpaceRepresentative.
 * @author Anali Bailey */
public class MenuPopup{
    /** Outputs a menu with multiple options for the user and takes in user input to provide the information according to their requests. */
    public void printMenu() throws IOException{ //throws IOException{} FOR FILE READER
        Scanner input = new Scanner(System.in);
        Scientist scientist = new Scientist(null, null);
        int mainMenuChoice;
        int ScChoice, ScChoice1, ScChoice2;
        int SpRepChoice;
        int PolChoice;
        int AdminChoice;
        do{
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

            mainMenuChoice = input.nextInt();

            switch(mainMenuChoice){
                case 1:
                    do{
                        System.out.println("**********************************");
                        System.out.println("Scientist");
                        System.out.println("**********************************");
                        System.out.println("Enter A Value For An\nAction You Wish To Execute");
                        System.out.println("**********************************");

                        System.out.println("|1. Track Objects in Space");
                        System.out.println("|2. Assess Orbit Status");
                        System.out.println("|3. Back");

                        ScChoice = input.nextInt();

                        switch (ScChoice) {
                            case 1:
                                do{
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

                                    ScChoice1 = input.nextInt();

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
                                    System.out.println("**********************************");
                                    System.out.println("Assess Orbit Status");
                                    System.out.println("**********************************");
                                    System.out.println("Enter A Value For An\nAction You Wish To Execute");
                                    System.out.println("**********************************");

                                    System.out.println("|1. Track Objects in LEO");
                                    System.out.println("|2. Assess if Debris is Still in Orbit");
                                    System.out.println("|3. Back");
                            
                                    ScChoice2 = input.nextInt();

                                    if(ScChoice2 == 1){
                                        scientist.trackObjectsInLEO();
                                    }
                                    if(ScChoice2 == 2){
                                        scientist.assessOrbitStatus();
                                    }
                                }while(ScChoice2 != 3);
                            break;
                        }
                    }while(ScChoice != 3);
                break;

                case 2:
                    do{
                        System.out.println("**********************************");
                        System.out.println("Space Agency Representative");
                        System.out.println("**********************************");
                        System.out.println("Enter A Value For An\nAction You Wish To Execute");
                        System.out.println("**********************************");

                        System.out.println("|1. Analyze Long-Term Impact");
                        System.out.println("|2. Generate Density Reports");
                        System.out.println("|3. Back");

                        SpRepChoice = input.nextInt();
                    }while(SpRepChoice != 3);
                break;

                case 3:
                    do{
                        System.out.println("**********************************");
                        System.out.println("Policymaker");
                        System.out.println("**********************************");
                        System.out.println("Enter A Value For An\nAction You Wish To Execute");
                        System.out.println("**********************************");

                        System.out.println("|1. Review Reports on Debris Impact");
                        System.out.println("|2. Assess Risk Levels for Future Space Missions");
                        System.out.println("|3. Back");

                        PolChoice = input.nextInt();
                    }while(PolChoice != 3);
                break;

                case 4:
                    do{
                        System.out.println("**********************************");
                        System.out.println("Administrator");
                        System.out.println("**********************************");
                        System.out.println("Enter A Value For An\nAction You Wish To Execute");
                        System.out.println("**********************************");

                        System.out.println("|1. Create User");
                        System.out.println("|2. Manage User");
                        System.out.println("|3. Delete User");
                        System.out.println("|4. Back");

                        AdminChoice = input.nextInt();
                    }while(AdminChoice != 4);
                break;
            }
        } while(mainMenuChoice != 5);
        input.close();
    }
}
