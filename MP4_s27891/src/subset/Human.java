package subset;

import java.util.List;

public class Human {
    private String name;
    private String surname;
    private Faith belief;
    private Faith managedBelief;

    public Human(String name, String surname) throws CustomConstraintException{
        try{
        setName(name);
        setSurname(surname);
        }catch(CustomConstraintException ex){
            throw new CustomConstraintException("The name and surname during creating of the object cannot be set to the same value!");
        }
    }

    public void setName(String name) throws CustomConstraintException {
        checkStringNames(name);
        if(surname!=null)
            if(surname.equals(name)){
                throw new CustomConstraintException("Name cannot be of the same value as surname!");
            }
        this.name = name;
    }

    public void setSurname(String surname) throws CustomConstraintException {
        checkStringNames(surname);
        if(name!=null)
            if(name.equals(surname)){
                throw new CustomConstraintException("Surname cannot be of the same value as name!");
            }
        this.surname = surname;
    }
    public static void checkStringNames(String stringArgument){
        if (stringArgument == null){
            throw new NullPointerException("String cannot be nullable!");
        } else if (stringArgument.isBlank()) {
            throw new IllegalArgumentException("String cannot be blank!");
        } else if (!stringArgument.matches("^[A-Z][a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("The format of string has to be: 1 capital letter at beggining and then at least two small letters!");
        }
    }
    //Association Superset
    //ADD
    public void addFaith(Faith belief){
        if(belief == null)
            throw new NullPointerException("Reference to faith cannot be null!");

        if(this.belief == null){
            this.belief = belief;
            //Reverse Connection
            if(!belief.isBeliever(this)){
                belief.addBeliver(this);
            }
        }
    }
    //Remove
    public void removeFaith() throws SubsetConstraintException {
        if(managedBelief!=null)
            throw new SubsetConstraintException("We cannot remove superset (religion) due to fact that Human is a priest, first he has to be demoted to be only believer!");
        if(this.belief!=null){
        Faith removedFaith = this.belief;
        this.belief=null;
            //Reverse Removal
            if(removedFaith.isBeliever(this)){
                removedFaith.removeBeliever(this);
            }
        }
    }
    //Association Subset
    //ADD
    public void addManagedFaith(Faith managedBelief) throws SubsetConstraintException {
        if(managedBelief == null)
            throw new NullPointerException("Reference to managed belief cannot be null!");
        if(belief == null)
            throw new SubsetConstraintException("Human cannot become a priest if he doesn't belief!");
        if(managedBelief != belief)
            throw new SubsetConstraintException("Human cannot become a priest in "+managedBelief.getName()+" faith, because he believes in "+this.belief.getName()+"!");
        if(this.managedBelief == null){
            this.managedBelief = managedBelief;
            //Reverse Connection
            if(!managedBelief.isPriest(this))
                managedBelief.addPriest(this);
        }
    }
    //Remove
    public void removeManagedFaith(){
        //Reverse Removal
        if(managedBelief!=null){
            Faith removedManagedFaith = this.managedBelief;
            this.managedBelief=null;
            removedManagedFaith.removePriest(this);

        }
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public Faith getBelief() {
        return belief;
    }

    public Faith getManagedBelief() {
        return managedBelief;
    }
    @Override
    public String toString() {
        String s = "Human{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'';
        if(belief!=null) {
            s += ", belief=" + belief;

            if (managedBelief != null)
                s += ", managedBelief=" + managedBelief;
        }else{
            s += ", ATHEIST!";
        }
        return s+'}';
    }
}
