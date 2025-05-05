package cs3331System;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.BufferedReader;
//import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
//import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 *This class handles the Administrator objects by extending the GeneralMember class and managing new and existing accounts.
 *@author Mia Villela */
public class Administrator extends GeneralMember{
    /** Constructs an Administrator object with no parameters. */
    public Administrator(){
        super();
    };

    //new new
    /** Constructs an Administrator object with all parameters. 
     * @param memberUsernameIn The username for the GeneralMember object
     * @param memberPasswordIn The password for the GeneralMember object
     * @param memberNameIn The name of the GeneralMember object
     * @param memberTypeIn The type of account for the GeneralMember object
    */
    public Administrator(String memberUsernameIn, String memberPasswordIn, String memberNameIn, String memberTypeIn){
        super(memberUsernameIn,memberPasswordIn,memberNameIn,memberTypeIn);
    }
    //new new

    /** An account is created by the administrator for any other actor of the system (e.g., Scientist, PolicyMaker, SpaceRepresentative, Administrator). */
    public void createUser(HashMap<String,GeneralMember> memberMapIn){
        ActorFactory userFactory = new ActorFactory();
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the type of account to be created: ('scientist','administrator','spacerepresentative','policymaker')");
        String accountType = input.next();
        System.out.println("Enter your name: ");
        String name = input.next();
        System.out.println("Enter a username: ");
        String username = input.next();
        System.out.println("Enter a unique password: ");
        String password = input.next();
        
        try{
            if (memberMapIn.size()==0 || !memberMapIn.containsKey(username)){
                GeneralMember newUser = userFactory.getActor(accountType,username,password,name);
                memberMapIn.put(username, newUser);
                String inputFile = "accounts.csv";
                boolean fileExists = new File(inputFile).exists();



                try (PrintWriter pw = new PrintWriter(new FileWriter(inputFile))){
                    pw.println("Username,Password");
                    for (Map.Entry<String, GeneralMember> entry : memberMapIn.entrySet()) {
                        GeneralMember temp = entry.getValue();
                        String[] line = new String[]{entry.getKey(),temp.getMemberPassword()};
                        pw.println(String.join(",",line));
                    }
                } catch (IOException e) {
                    System.out.println("The file is not being read properly.");
                }
        
                System.out.println("new user created");
            }else{
                System.out.println("The username entered is taken. Please try to create an account again.");
            }

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());

        }
    }

    /** An account is deleted by the administrator for any other actor of the system (e.g., Scientist, PolicyMaker, SpaceRepresentative, Administrator). */
    public void deleteUser(HashMap<String,GeneralMember> memberMapIn){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the name: ");
        String name = input.next();
        System.out.println("Enter the username: ");
        String username = input.next();

        if (memberMapIn.size()!=0 || memberMapIn.containsKey(username)){
            memberMapIn.remove(username);

            String inputFile = "accounts.csv";
    
            try (PrintWriter pw = new PrintWriter(new FileWriter(inputFile))){
                pw.println("Username,Password");
                for (Map.Entry<String, GeneralMember> entry : memberMapIn.entrySet()) {
                    GeneralMember temp = entry.getValue();
                    String[] line = new String[]{entry.getKey(),temp.getMemberPassword()};
                    pw.println(String.join(",",line));
                }
            } catch (IOException e) {
                System.out.println("The file is not being read properly.");
            }
            System.out.println("user was modified");
        }else{
            System.out.println("The username entered does not exist.");
        }


    }

    /** An account is managed by the administrator for any other actor of the system (e.g., Scientist, PolicyMaker, SpaceRepresentative, Administrator). */
    public void manageUser(HashMap<String,GeneralMember> memberMapIn){
        String inputFile = "accounts.csv";


        Scanner userInput = new Scanner(System.in);

        System.out.println("Please enter your username: ");
        String username = userInput.next();
        System.out.println("Please enter your password: ");
        String password = userInput.next();
        System.out.println("Would you like to change your username or password? ");
        String changeParam = userInput.next();

        String confirmChange;

        if(memberMapIn.containsKey(username)){
            GeneralMember temp = memberMapIn.get(username);
            String currentPassword = temp.getMemberPassword();
            String currentUsername = temp.getMemberUsername();

            if(password.equals(currentPassword)){
                if(changeParam.equalsIgnoreCase("password")){
                    System.out.println("Enter the new password: ");
                    String newPassword = userInput.next();
                    System.out.println("Confirm the changes: (Enter 'yes' or 'no')");
                    confirmChange = userInput.next();
                    if(confirmChange.equalsIgnoreCase("yes")){
                        temp.setMemberPassword(newPassword);
                    }else{
                        System.out.println("Changes cannot be made, please try again.");
                    }
                    
                }
                else if(changeParam.equalsIgnoreCase("username")){
                    System.out.println("Enter the new username: ");
                    String newUsername = userInput.next();
                    System.out.println("Confirm the changes: (Enter 'yes' or 'no')");
                    confirmChange = userInput.next();
                    if(confirmChange.equalsIgnoreCase("yes")){
                        temp.setMemberUsername(newUsername);
                        memberMapIn.remove(username);
                        memberMapIn.put(newUsername,temp);
                    }else{
                        System.out.println("Changes cannot be made, please try again.");
                    }

                }else{
                    System.out.println("An unvalid parameter to change was entered.");
                }
                try (PrintWriter pw = new PrintWriter(new FileWriter(inputFile))){
                    pw.println("Username,Password");
                    for (Map.Entry<String, GeneralMember> entry : memberMapIn.entrySet()) {
                        GeneralMember tempUser = entry.getValue();
                        String[] line = new String[]{entry.getKey(),tempUser.getMemberPassword()};
                        pw.println(String.join(",",line));
                    }
                } catch (IOException e) {
                    System.out.println("The file is not being read properly.");
                }
            }else {
                System.out.println("The password entered does not match the password in the system.");
            }

            
        }else{
            System.out.println("The username was not found the system.");
        }
    }
}
