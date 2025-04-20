import java.io.IOException;

interface DebrisImpactReport {
    public void generateImpactReport() throws IOException;
    
}
interface RiskLevel {
    public void generateRiskLevel() throws IOException;
    
}

class PolicyMaker implements GeneralMember, DebrisImpactReport, RiskLevel{
    public String name;
    public String department;

    public PolicyMaker(String nameIn, String deptIn){
        this.name = nameIn;
        this.department = deptIn;
    }

    public void setName(String nameIn){
        this.name = nameIn;
    }
    public void setDepartment(String departmentIn){
        this.department = departmentIn;
    }
    public String getName(){
        return this.name;
    }
    public String getDepartment(){
        return this.department;
    }
    public void generateImpactReport() throws IOException{
        System.out.println("Debris impact report generated.");
    }

    public void generateRiskLevel() throws IOException{
        System.out.println("Risk levels were assessed.");
    }

    
}