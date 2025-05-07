package cs3331System;

/** This class acts as an account factory, implementing the Factory design pattern by creating a new object depending on the desired type of account.
 * @author Mia Villela
 */
class ActorFactory {
    /**Takes in the new type of account, username, password, and name to return a new object of type Scientist, Administrator, SpaceRepresentative,
     * PolicyMaker depending on the data given.
     * @param memberUsernameIn The username for the object
     * @param memberPasswordIn The password for the object
     * @param memberNameIn The name of the object
     * @param memberTypeIn The type of account for the object
     */
    public GeneralMember getActor(String memberTypeIn, String memberUsernameIn, String memberPasswordIn, String memberNameIn){
        if (memberTypeIn.equalsIgnoreCase("scientist")){
            return new Scientist(memberUsernameIn,memberPasswordIn,memberNameIn,memberTypeIn);
        }else if(memberTypeIn.equalsIgnoreCase("administrator")){
            return new Administrator(memberUsernameIn,memberPasswordIn,memberNameIn,memberTypeIn);
        }else if(memberTypeIn.equalsIgnoreCase("spacerepresentative")){
            return new SpaceRepresentative(memberUsernameIn,memberPasswordIn,memberNameIn,memberTypeIn);
        }else if(memberTypeIn.equalsIgnoreCase("policymaker")){
            return new PolicyMaker(memberUsernameIn,memberPasswordIn,memberNameIn,memberTypeIn);
        }
        throw new IllegalArgumentException("Invalid actor type: " + memberTypeIn);
    }
    
}