package xor;

import subset.Faith;

import java.time.LocalDateTime;

/**
Business case for the wild animal is that at the same time the animal cannot be at the Zoo or at the wildlife reserve. Hence, we need to apply XOR constraint,
 which restricts our associations to have only one connection from WildAnimal either to Zoo or WildlifeSanctuary. The key aspect, is that many animals can be present at Zoo or Wildlife Sanctuary,
 but at one time animal can be at Zoo or Wildlife sanctuary. Of course code implementation ensures, that there may be multiple changes
 (e.g.: Animal goes from Zoo to Sanctuary then back to Zoo which may be the same or different one).
 */
public class WildAnimal {
    private String name;
    private String species;
    private LocalDateTime birthdate;

    private Zoo zoo;
    private WildlifeSanctuary sanctuary;

    public WildAnimal(String name,String species ,int year, int month, int day, int hour, int minute) {
        setName(name);
        setSpecies(species);
        setBirthdate(LocalDateTime.of(year,month,day,hour,minute));
    }
    public WildAnimal(String name,String species, LocalDateTime birthdate) {
        setName(name);
        setSpecies(species);
        setBirthdate(birthdate);
    }

    public void setName(String name) {
        if (name == null){
            throw new NullPointerException("Name of the wild animal cannot be nullable!");
        } else if (name.isBlank()) {
            throw new IllegalArgumentException("Name of the wild animal cannot be blank!");}

        this.name = name;
    }
    public void setSpecies(String species) {
        if (species == null){
            throw new NullPointerException("Species of the wild animal cannot be nullable!");
        } else if (name.isBlank()) {
            throw new IllegalArgumentException("Species of the wild animal cannot be blank!");}

        this.species = species;
    }

    public void setBirthdate(LocalDateTime possibleBirthDate) {
        if(possibleBirthDate==null)
            throw new NullPointerException("Birth date of wild animal cannot be null!");
        if(possibleBirthDate.isAfter(LocalDateTime.now()))
            throw new IllegalArgumentException("Birth Date of the wild animal cannot be in the future!");

        this.birthdate =possibleBirthDate;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getBirthdate() {
        return birthdate;
    }
    //Association Animal-Zoo
    //Adding the association
    public Zoo getZoo() {
        return zoo;
    }

    /**
     * Adding the link in one of the XOR associations.
     * @param zoo - where animal is going to live and be watched by visitors
     */
    public void addZoo(Zoo zoo) throws MutuallyExclusiveAssociationException {
        if(zoo == null)
            throw new NullPointerException("Reference to zoo cannot be null!");
        //Here I implement proper if statements, so exceptions can be thrown when there is already an association in place!
        if(isInSanctuary()){
            throw new MutuallyExclusiveAssociationException("We cannot add to a zoo, because the Animal is already in a Sanctuary!");
        } else if (isInZoo()) {
            throw new MutuallyExclusiveAssociationException("We cannot add to a zoo, because the Animal is already in a Zoo!");
        }else{
            this.zoo = zoo;
            //Reverse Connection
            if(!zoo.containsWildAnimal(this)){
                zoo.addExhibit(this);
            }
       }
    }
    /**
     * Method for removing the link between Animal and WildlifeSanctuary, with reverse connection removal mechanism.
     */
    public void removeZoo(){
        if(isInZoo()){
            Zoo zoo = this.zoo;
            this.zoo = null;
            if(zoo.containsWildAnimal(this)){
                zoo.removeExhibit(this);
            }
        }
    }
    /**
     * Method used in XOR constraint implementation
     * @return whether Animal is in Zoo (has a reference to Zoo inside himself)
     */
    public boolean isInZoo(){
        return this.zoo != null;
    }
    //Association Animal-WildlifeSanctuary

    public WildlifeSanctuary getSanctuary() {
        return sanctuary;
    }

    /**
     * Adding the link in one of the XOR associations.
     * @param wildlifeSanctuary - where animal is going to live an rest
     */
    public void addWildLifeSanctuary(WildlifeSanctuary wildlifeSanctuary) throws MutuallyExclusiveAssociationException {
        if(wildlifeSanctuary == null)
            throw new NullPointerException("Reference to wildlife sanctuary cannot be null!");

        //Here I implement proper if statements, so exceptions can be thrown when there is already an association in place!
        if(isInSanctuary()){
            throw new MutuallyExclusiveAssociationException("We cannot add to a sanctuary, because the Animal is already in a Sanctuary!");
        } else if (isInZoo()) {
            throw new MutuallyExclusiveAssociationException("We cannot add to a sanctuary, because the Animal is already in a Zoo!");
        }else{
            this.sanctuary = wildlifeSanctuary;
            //Reverse Connection:
            if(!wildlifeSanctuary.containsWildAnimal(this)){
                wildlifeSanctuary.addInhabitant(this);
            }
        }

    }

    /**
     * Method for removing the link between Animal and WildlifeSanctuary, with reverse connection removal mechanism.
     */
    public void removeWildLifeSanctuary(){
        if(isInSanctuary()){
            WildlifeSanctuary wildlifeSanctuary = this.sanctuary;
            this.sanctuary = null;
            if(wildlifeSanctuary.containsWildAnimal(this)){
                wildlifeSanctuary.removeInhabitant(this);
            }
        }
    }

    /**
     * Method used in XOR constraint implementation
     * @return whether Animal is in Wildlife Sanctuary  (has a reference to Wildlife Sanctuary inside himself)
     */
    public boolean isInSanctuary(){
        return this.sanctuary != null;
    }

    @Override
    public String toString() {
        return "WildAnimal{" +
                "name='" + name + '\'' +
                ", species='" + species + '\'' +
                ", birthdate=" + birthdate +
                '}';
    }
}
