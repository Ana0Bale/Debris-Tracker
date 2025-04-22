package cs3331System;

/**
 *This class handles the Administrator objects by implementing the GeneralMember interface.
 *@author Mia Villela */
class Administrator implements GeneralMember{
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

    /** An account is created by the administrator for any other actor of the system (e.g., Scientist, PolicyMaker, SpaceRepresentative). */
    public void createUser(){
        System.out.println("new user created");
    }

    /** An account is deleted by the administrator for any other actor of the system (e.g., Scientist, PolicyMaker, SpaceRepresentative). */
    public void deleteUser(){
        System.out.println("user was deleted");
    }

    /** An account is managed by the administrator for any other actor of the system (e.g., Scientist, PolicyMaker, SpaceRepresentative). */
    public void manageUser(){
        System.out.println("user was modified");
    }

    
}
