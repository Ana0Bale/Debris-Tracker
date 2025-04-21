/* This interface serves as a blueprint for all actor classes including the Administrator, Scientist, PolicyMaker, and SpaceRepresentative. */
interface GeneralMember{
    /** 
     * Sets the name of the administrator.
     * @param nameIn The name of the administrator. */
    public void setName(String nameIn);
    
    public void setDepartment(String departmentIn);
    public String getName();
    public String getDepartment();
}
