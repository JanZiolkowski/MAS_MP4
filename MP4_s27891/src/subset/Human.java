package subset;

public class Human {
    private String name;
    private String surname;
    private Faith belief;
    private Faith managedBelief;

    public Human(String name, String surname) {
        setName(name);
        setSurname(surname);
    }

    public void setName(String name) {
        checkStringNames(name);
        if(surname!=null)
            if(surname.equals(name)){
                throw new IllegalArgumentException("Name cannot be of the same value as surname!");
            }
        this.name = name;
    }

    public void setSurname(String surname) {
        checkStringNames(name);
        if(name!=null)
            if(name.equals(surname)){
                throw new IllegalArgumentException("Surname cannot be of the same value as name!");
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
    public void removeFaith() throws SubsetException {
        if(managedBelief!=null)
            throw new SubsetException("We cannot remove superset (religion) due to fact that Human is a priest, first he has to be demoted to be only believer!");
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
    public void addManagedFaith(Faith managedBelief) throws SubsetException {
        if(managedBelief == null)
            throw new NullPointerException("Reference to managed belief cannot be null!");
        if(managedBelief != belief)
            throw new SubsetException("The believer cannot become a priest in faith which he does not belief!");
        if(this.managedBelief == null){
            this.managedBelief = managedBelief;
            //Reverse Connection
            if(!managedBelief.isBeliever(this))
                managedBelief.addBeliver(this);
        }
    }
    //Remove
    public void removeManagedFaith(){
        if(managedBelief!=null){
            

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


}
