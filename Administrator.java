class Administrator implements GeneralMember{
    public String name;
    public String department;

    public Administrator(String nameIn, String departmentIn){
        this.name = nameIn;
        this.department = departmentIn;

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

    public void createUser(){
        System.out.println("new user created");
    }
    public void deleteUser(){
        System.out.println("user was deleted");
    }
    public void manageUser(){
        System.out.println("user was modified");
    }

    
}