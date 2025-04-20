import java.io.IOException;

interface ImpactAnalysis{
    public void longTermImpact() throws IOException;
}

interface DebrisDensityAnalysis{
    public void debrisDensityReport() throws IOException;
}

public class SpaceRepresentative implements GeneralMember, ImpactAnalysis, DebrisDensityAnalysis {
    public String name;
    public String department;

    public SpaceRepresentative(String nameIn, String deptIn){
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
    public void longTermImpact() throws IOException{
        System.out.println("Analyze long term impact");
    }
    public void debrisDensityReport() throws IOException{
        System.out.println("Report on density of debris");
    }
}