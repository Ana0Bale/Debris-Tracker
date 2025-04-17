package cs3331System;

import java.util.LinkedList;
//import java.io.BufferedReader;
//import java.io.FileNotFoundException;
//import java.io.FileReader;
//import java.io.IOException;
//import java.util.ArrayList;
import java.util.Scanner;

public class MenuPopup{
    public LinkedList<RocketBody> rocketbodyObjectsList;
    public LinkedList<Debris> debrisObjectsList;
    public LinkedList<Payload> payloadObjectsList; 
    public LinkedList<Unknown> unknownObjectsList;
    public LinkedList<LeoObject> LeoObjectsList;
    public MenuPopup(LinkedList<RocketBody> rocketbodyObjectsList, LinkedList<Debris> debrisObjectsList, LinkedList<Payload> payloadObjectsList, LinkedList<Unknown> unknownObjectsList, LinkedList<LeoObject> LeoObjectsList){
        this.rocketbodyObjectsList = rocketbodyObjectsList;
        this.debrisObjectsList = debrisObjectsList;
        this.payloadObjectsList = payloadObjectsList;
        this.unknownObjectsList = unknownObjectsList;
        this.LeoObjectsList = LeoObjectsList;

    }
    public void printMenu(){ //throws IOException{} FOR FILE READER
        Scanner input = new Scanner(System.in);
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
                                        for(int i = 0; i < rocketbodyObjectsList.size(); i++){
                                            RocketBody rocketbody = rocketbodyObjectsList.get(i);
                                            System.out.println(rocketbody);
                                        }
                                    }
                                    else if(ScChoice1 == 2){
                                        for(int i = 0; i < debrisObjectsList.size(); i++){
                                            Debris debris = debrisObjectsList.get(i);
                                            System.out.println(debris);
                                        }
                                    }
                                    else if(ScChoice1 == 3){
                                        for(int i = 0; i < payloadObjectsList.size(); i++){
                                            Payload payload = payloadObjectsList.get(i);
                                            System.out.println(payload);
                                        }
                                    }
                                    else if(ScChoice1 == 4){
                                        for(int i = 0; i < unknownObjectsList.size(); i++){
                                            Unknown unknown = unknownObjectsList.get(i);
                                            System.out.println(unknown);
                                        }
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
