package cs3331System;

import java.io.IOException;
/** This interface provides a method for the generation of a debris impact report for the SpaceRepresentative.
 * @author Mia Villela */
interface DebrisImpactReport {
    /** Review reports on Debris impact. */
    public void generateImpactReport() throws IOException;
}
/** This interface enables the SpaceRepresentative to asses risk levels. 
 * @author Mia Villela */
interface RiskLevel {
    /** Assess risk levels. */
    public void generateRiskLevel() throws IOException;
}

/**
 * This class provides a blueprint of all the functionality for a PolicyMaker.
 * @author Mia Villela */
class PolicyMaker implements GeneralMember, DebrisImpactReport, RiskLevel{
    /** The name of the PolicyMaker. */
    public String name;
    /** The name of the department the PolicMaker belongs to. */
    public String department;

    /** Contructs a PolicyMaker object. */
    PolicyMaker(){};

    /** Constructs a PolicyMaker object with their name and department.
     * @param nameIn The name of the PolicyMaker. 
     * @param deptIn The department the PolicyMaker belongs to. */
    public PolicyMaker(String nameIn, String deptIn){
        this.name = nameIn;
        this.department = deptIn;
    }

    /** 
     * Sets the name of the PolicyMaker.
     * @param nameIn The name of the PolicyMaker. */
    public void setName(String nameIn){
        this.name = nameIn;
    }
    /** Sets the department the PolicyMaker belongs to.
     *  @param The PolicyMaker's department. */
    public void setDepartment(String departmentIn){
        this.department = departmentIn;
    }
    /** Gets the name of the PolicyMaker.
     * @return The name of the PolicyMaker. */
    public String getName(){
        return this.name;
    }
    /** Gets the department of the PolicyMaker.
     * @return The department the PolicyMaker belongs to. */
    public String getDepartment(){
        return this.department;
    }
    /** Generates an impact report. */
    public void generateImpactReport() throws IOException{
        System.out.println("Debris impact report generated.");
    }

    /** Provides assess risk levels. */
    public void generateRiskLevel() throws IOException{
        System.out.println("Risk levels were assessed.");
    }

    
}
