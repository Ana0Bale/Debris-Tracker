package cs3331System;

/** This class serves as a blueprint for all actor classes including the Administrator, Scientist, PolicyMaker, and SpaceRepresentative. 
 * @author Mia Villela
*/
public class GeneralMember{
    /**The username that belongs to the account. */
    public String memberUsername;
    /**The password that belongs to the account. */
    public String memberPassword;
    /**The name that belongs to the account. */
    public String memberName;
    /**The type of account. */
    public String memberType;

    /**Creates a GeneralMember object. */
    public GeneralMember(){};

    /**Creates a GeneralMember object will all parameters. 
     * @param memberUsernameIn The username for the GeneralMember object
     * @param memberPasswordIn The password for the GeneralMember object
     * @param memberNameIn The name of the GeneralMember object
     * @param memberTypeIn The type of account for the GeneralMember object
    */
    public GeneralMember(String memberUsernameIn, String memberPasswordIn, String memberNameIn, String memberTypeIn){
        this.memberUsername = memberUsernameIn;
        this.memberPassword = memberPasswordIn;
        this.memberName = memberNameIn;
        this.memberType = memberTypeIn;
    }


    /**Sets the username for the GeneralMember object. */
    public void setMemberUsername(String usernameIn){
        this.memberUsername = usernameIn;
    }
    /**Sets the password for the GeneralMember object. */
    public void setMemberPassword(String passwordIn){
        this.memberPassword = passwordIn;
    }
    /**Sets the name for the GeneralMember object. */
    public void setMemberName(String nameIn){
        this.memberName = nameIn;
    }
    /**Sets the type of account for the GeneralMember object. */
    public void setMemberType(String typeIn){
        this.memberType = typeIn;
    }


    /**Gets the username of the GeneralMember object. */
    public String getMemberUsername(){
        return this.memberUsername;
    }
    /**Gets the password of the GeneralMember object. */
    public String getMemberPassword(){
        return this.memberPassword;
    }
    /**Gets the name of the GeneralMember object. */
    public String getMemberName(){
        return this.memberName;
    }
    /**Gets the type of account for the GeneralMember object. */
    public String getMemberType(){
        return this.memberType;
    }

    /**Formats the data of the GeneralMember object. */
    public String toString(){
        return "Name: "+memberName+" Username: "+memberUsername+" Password: "+memberPassword+" Account Type: "+memberType;
    }

}

