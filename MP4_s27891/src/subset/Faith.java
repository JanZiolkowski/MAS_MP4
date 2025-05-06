package subset;
import java.util.ArrayList;
import java.util.List;
public class Faith {

    private String name;
    private boolean isMonoteistic;
    private List<Human> believers;
    private List<Human> priests;

    public Faith(String name, boolean isMonoteistic) {
        setName(name);
        this.isMonoteistic = isMonoteistic;
        believers = new ArrayList<>();
        priests = new ArrayList<>();
    }

    public void setName(String name) {
        checkStringNameOfFaith(name);
        this.name = name;
    }

    public void setMonoteistic(boolean monoteistic) {
        isMonoteistic = monoteistic;
    }

    public static void checkStringNameOfFaith(String stringArgument){
        if (stringArgument == null){
            throw new NullPointerException("String cannot be nullable!");
        } else if (stringArgument.isBlank()) {
            throw new IllegalArgumentException("String cannot be blank!");
        } else if (!stringArgument.matches("^[A-Z][a-zA-Z]{4,}$")) {
            throw new IllegalArgumentException("The format of string has to be: 1 capital letter at beggining and then at least four small letters!");
        }
    }
    //Association Superset
    //ADD
    public void addBeliver(Human human){
        if(human == null)
            throw new NullPointerException("Reference to believer cannot be null!");
        if(!isBeliever(human)) {
            believers.add(human);
            //Reverse Connection
            if (human.getBelief()==null)
                human.addFaith(this);
        }
    }
    //Method for checking reference
    public boolean isBeliever(Human human){
        return believers.contains(human);
    }
    //Remove
    public void removeBeliever(Human human) throws SubsetConstraintException {
        if(priests.contains(human)){
            throw new SubsetConstraintException("We cannot remove believer due to fact that Human is a priest in this faith.First he has to be demoted to be only believer!");
        }
        if(isBeliever(human)){
            believers.remove(human);
            //Reverse Removal
            if(human.getBelief()==this){
                human.removeFaith();
            }
        }
    }

    //Association Subset
    //ADD
    public void addPriest(Human human) throws SubsetConstraintException {
        if(human == null)
            throw new NullPointerException("Reference to priest cannot be null!");
        if(!isBeliever(human)){
            throw new SubsetConstraintException("This Human doesn't believe in this religion, hence he cannot become a priest and manage faith!");}
        else{
            if(!isPriest(human)) {
                priests.add(human);
                //Reverse Connection
                if (human.getManagedBelief()==null)
                    human.addManagedFaith(this);
            }
        }
    }

    //Method for checking reference
    public boolean isPriest(Human human){
        return priests.contains(human);
    }

    //Remove
    public void removePriest(Human human){
            if(isPriest(human)){
                priests.remove(human);
                //Reverse Removal
                if(human.getBelief()==this){
                    human.removeManagedFaith();
                }
            }
    }

    public String getName() {
        return name;
    }

    public boolean isMonoteistic() {
        return isMonoteistic;
    }

    /*
        Getter for Belivers
         */
    public List<Human> getBelievers() {
        return new ArrayList<>(believers);
    }
    /*
    Getter for Priests
     */
    public List<Human> getPriests() {
        return new ArrayList<>(priests);
    }

    @Override
    public String toString() {
        return "Faith{" +
                "name='" + name + '\'' +
                '}';
    }
}
