package cs3331System;

/* This interface serves as a blueprint for all actor classes including the Administrator, Scientist, PolicyMaker, and SpaceRepresentative. */
interface GeneralMember{
    /** 
     * Sets the name of the general member.
     * @param nameIn The name of the general member. */
    public void setName(String nameIn);

    /** Sets the department the generel member belongs to.
     *  @param The general member's department. */
    public void setDepartment(String departmentIn);

    /** Gets the name of the general member.
     * @return The name of the general member. */
    public String getName();

    /** Gets the department of the general member.
     * @return The department the general member belongs to. */
    public String getDepartment();
}
