import java.io.IOException;

interface MissionControl extends TrackingSystem, ImpactAnalysis, DebrisDensityAnalysis, RiskLevel, DebrisImpactReport {
    //TrackingSystem
    public void trackRocketBodyInSpace() throws IOException;
    public void trackDebrisInSpace() throws IOException;
    public void trackPayloadInSpace() throws IOException;
    public void trackUnknownInSpace() throws IOException;
    public void trackObjectsInLEO() throws IOException;
    public void assessOrbitStatus() throws IOException;
    
    //ImpactAnalysis
    public void longTermImpact() throws IOException;
    //DebrisDensityAnalysis
    public void debrisDensityReport() throws IOException;

    //DebrisImpactReport
    public void generateImpactReport() throws IOException;
    //RiskLevel
    public void generateRiskLevel() throws IOException;
}
