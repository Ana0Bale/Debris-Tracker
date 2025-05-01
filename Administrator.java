//package cs3331System;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
 *This class handles the Administrator objects by implementing the GeneralMember interface.
 *@author Mia Villela */
public class Administrator implements GeneralMember{
    /** The name of the administrator. */
    public String name;
    /** The name of the department that the administrator belongs to. */
    public String department;

    /** Constructs an Administrator object with no parameters. */
    public Administrator(){};

    /** Constructs an Administrator object and sets the name and department of the person. 
     * @param nameIn The name of the administrator.
     * @param departmentIn The name of the department to which the administrator belongs. */
    public Administrator(String nameIn, String departmentIn){
        this.name = nameIn;
        this.department = departmentIn;
    }

    /** 
     * Sets the name of the administrator.
     * @param nameIn The name of the administrator. */
    public void setName(String nameIn){
        this.name = nameIn;
    }

    /** Sets the department the administrator belongs to.
     *  @param The administrator's department. */
    public void setDepartment(String departmentIn){
        this.department = departmentIn;
    }

    /** Gets the name of the administrator.
     * @return The name of the administrator. */
    public String getName(){
        return this.name;
    }

    /** Gets the department of the administrator.
     * @return The department the administrator belongs to. */
    public String getDepartment(){
        return this.department;
    }

    //@Override
    /** An account is created by the administrator for any other actor of the system (e.g., Scientist, PolicyMaker, SpaceRepresentative). */
    public void createUser(HashMap<Integer,Scientist> sciMap,HashMap<Integer,Administrator> adminMap,HashMap<Integer,SpaceRepresentative> sRMap,HashMap<Integer,PolicyMaker> pMMap, int idCounterIn){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the type of account to be created: ('scientist','administrator','spacerepresentative','policymaker')");
        String accountType = input.next();
        System.out.println("Enter your name: ");
        String name = input.next();
        System.out.println("Enter a username: ");
        String username = input.next();
        System.out.println("Enter a unique password: ");
        String password = input.next();

        if (accountType.equals("scientist")){
            Scientist newSci = new Scientist(name, accountType);
            sciMap.put(idCounterIn,newSci);

        } else if (accountType.equals("administrator")){
            Administrator newAdmin = new Administrator(name, accountType);
            adminMap.put(idCounterIn,newAdmin);

        } else if (accountType.equals("spacerepresentative")){
            SpaceRepresentative newSpaceRep = new SpaceRepresentative(name, accountType);
            sRMap.put(idCounterIn,newSpaceRep);

        } else if (accountType.equals("policymaker")){
            PolicyMaker newPolM = new PolicyMaker(name, accountType);
            pMMap.put(idCounterIn,newPolM);

        } else {
            System.out.println("Not a valid account type, please request to make an account again.");
        }

        String inputFile = "accounts.csv";
        boolean fileExists = new File(inputFile).exists();

        try {
            PrintWriter pw = new PrintWriter(new FileWriter(inputFile, true));
            if(!fileExists){
                pw.println("ID,username,password");

            }
            pw.println(idCounterIn+","+username+","+password);
            pw.close();

        }catch(IOException e){
            System.out.println("The file does not exist.");

        }
        System.out.println("Your user ID is: "+idCounterIn);

        //System.out.println("new user created");
    }

    /** An account is deleted by the administrator for any other actor of the system (e.g., Scientist, PolicyMaker, SpaceRepresentative). */
    public void deleteUser(){
        System.out.println("user was deleted");
        Scanner userInput = new Scanner(System.in);
        System.out.println("Please enter the user ID: ");
        String userID = userInput.next();
        System.out.println("Please enter your username: ");
        String username = userInput.next();
        System.out.println("Please enter your password: ");
        String password = userInput.next();
        //System.out.println("Would you like to change your username or password? ");
        //String changeParam = userInput.next();


        String inputFile = "accounts.csv";
        
        List<String[]> csvData = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String currLine;
            //boolean firstcol = true;
            while((currLine = br.readLine()) != null){
                String[] content = currLine.split(",");
        
                if (content[0].equals(userID) && content[1].equals(username) && content[2].equals(password)){
                    continue;
                } 
                else {
                    csvData.add(content);
                }
            }
        } catch (IOException e) {
            System.out.println("The file is not being read properly.");
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(inputFile))){
            for(int i = 0;i<csvData.size();i++){
                String[] line = csvData.get(i);
                pw.println(String.join(",",line));
            }
        } catch (IOException e) {
            System.out.println("The file is not being read properly.");
        }
        //System.out.println("user was modified");
    }

    /** An account is managed by the administrator for any other actor of the system (e.g., Scientist, PolicyMaker, SpaceRepresentative). */
    public void manageUser(HashMap<Integer,Scientist> sciMap,HashMap<Integer,Administrator> adminMap,HashMap<Integer,SpaceRepresentative> sRMap,HashMap<Integer,PolicyMaker> pMMap){
        Scanner userInput = new Scanner(System.in);
        System.out.println("Please enter the user ID: ");
        String userID = userInput.next();
        System.out.println("Please enter your username: ");
        String username = userInput.next();
        System.out.println("Please enter your password: ");
        String password = userInput.next();
        System.out.println("Would you like to change your username or password? ");
        String changeParam = userInput.next();


        String inputFile = "accounts.csv";
        
        List<String[]> csvData = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String currLine;
            boolean firstcol = true;
            while((currLine = br.readLine()) != null){
                String[] content = currLine.split(",");
        
                if (content[0].equals(userID) && content[1].equals(username) && content[2].equals(password)){
                    System.out.println("HELLOOOO");
                    if(changeParam.equals("username")){
                        System.out.println("Enter the new username: ");
                        String newUsername = userInput.next();
                        content[1]= newUsername;
                    }else{
                        System.out.println("Enter the new password: ");
                        String newPassword = userInput.next();
                        content[2] = newPassword;
                    }
                }
                    
                csvData.add(content);
            }

        } catch (IOException e) {
            System.out.println("The file is not being read properly.");
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(inputFile))){
            for(int i = 0;i<csvData.size();i++){
                String[] line = csvData.get(i);
                pw.println(String.join(",",line));
            }
        } catch (IOException e) {
            System.out.println("The file is not being read properly.");
        }
        //System.out.println("user was modified");
    }
}
