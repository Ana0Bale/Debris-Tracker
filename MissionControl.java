package cs3331System;

import java.io.IOException;
/** 
 * This interface serves as a blueprint for all possible functionalities that contribute the mission control of the Space Operations System.
 * @author Mia Villela */
interface MissionControl extends TrackingSystem, ImpactAnalysis, DebrisDensityAnalysis, RiskLevel, DebrisImpactReport {
    /** Provides the information of all RocketBody. */
    public void trackRocketBodyInSpace() throws IOException;
    /** Provides the information of all Debris. */
    public void trackDebrisInSpace() throws IOException;
    /** Provides the information of all Payload. */
    public void trackPayloadInSpace() throws IOException;
    /** Provides the information of all Unknown objects. */
    public void trackUnknownInSpace() throws IOException;
    /** Provides the information of all space objects in the LEO orbit. */
    public void trackObjectsInLEO() throws IOException;
    /** Determines which Debris is still in orbit and have which have exited the orbit. The information is written to a text file. Orbital drift of all debris is also calculated.
     * Orbit status and orbital drift risk are added with two new columsn to the rso_metrics CSV file. */
    public void assessOrbitStatus() throws IOException;
    
    /** Analyzes long-term impact. */
    public void longTermImpact() throws IOException;
    /** Generates a density report. */
    public void debrisDensityReport() throws IOException;

    /** Review reports on Debris impact. */
    public void generateImpactReport() throws IOException;
    /** Assess risk levels. */
    public void generateRiskLevel() throws IOException;
}
