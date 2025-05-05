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
 * This class provides a blueprint of all the functionality for a PolicyMaker by extending the GeneralMember class and implementing its functionality interfaces.
 * @author Mia Villela */
public class PolicyMaker extends GeneralMember implements DebrisImpactReport, RiskLevel{
    /** Contructs a PolicyMaker object. */
    PolicyMaker(){
        super();
    }

    //new new
    /** Constructs an PolicyMaker object with all parameters. 
     * @param memberUsernameIn The username for the PolicyMaker object
     * @param memberPasswordIn The password for the PolicyMaker object
     * @param memberNameIn The name of the PolicyMaker object
     * @param memberTypeIn The type of account for the PolicyMaker object
    */
    public PolicyMaker(String memberUsernameIn, String memberPasswordIn, String memberNameIn, String memberTypeIn){
        super(memberUsernameIn,memberPasswordIn,memberNameIn,memberTypeIn);
    }
    //new new


    /** Generates an impact report. */
    public void generateImpactReport() throws IOException{
        System.out.println("Debris impact report generated.");
    }

    /** Provides assess risk levels. */
    public void generateRiskLevel() throws IOException{
        System.out.println("Risk levels were assessed.");
    }

    
}

    
}
