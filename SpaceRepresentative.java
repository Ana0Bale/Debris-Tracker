package cs3331System;

import java.io.IOException;
/** Enable the SpaceRepresentative to analyze long-term impact. */
interface ImpactAnalysis{
    /** Analyzes long-term impact. */
    public void longTermImpact() throws IOException;
}
/** Enable the SpaceRepresentative to generate a density report. */
interface DebrisDensityAnalysis{
    /** Generates a density report. */
    public void debrisDensityReport() throws IOException;
}

/** 
 * This class create a SpaceRepresentative object and implements the GeneralMember, ImpactAnalysis, and DebrisDensityAnalysis interfaces 
 * to execute their its different functionalities.
 * @author Mia Villela */
public class SpaceRepresentative implements GeneralMember, ImpactAnalysis, DebrisDensityAnalysis {
    /** The name of the SpaceRepresentative. */
    public String name;
    /** The department of the SpaceRepresentative. */
    public String department;

    /** Constructs a SpaceRepresentative with a name and department.
     * @param nameIn The name of the SpaceRepresentative.
     * @param deptIn The department of the SpaceRepresentative. */
    public SpaceRepresentative(String nameIn, String deptIn){
        this.name = nameIn;
        this.department = deptIn;
    }

    /** 
     * Sets the name of the SpaceRepresentative.
     * @param nameIn The name of the SpaceRepresentative. */
    public void setName(String nameIn){
        this.name = nameIn;
    }
    
    /** Sets the department the SpaceRepresentative belongs to.
     *  @param departmentIn SpaceRepresentative's department. */
    public void setDepartment(String departmentIn){
        this.department = departmentIn;
    }
    
    /** Gets the name of the SpaceRepresentative.
     * @return The name of the SpaceRepresentative. */
    public String getName(){
        return this.name;
    }
    
    /** Gets the department of the SpaceRepresentative.
     * @return The department the SpaceRepresentative belongs to. */
    public String getDepartment(){
        return this.department;
    }
    /** Analyzes long-term impact. */
    public void longTermImpact() throws IOException{
        System.out.println("Analyze long term impact");
    }

    /** Generates a density report. */
    public void debrisDensityReport() throws IOException{
        System.out.println("Report on density of debris");
    }
}
