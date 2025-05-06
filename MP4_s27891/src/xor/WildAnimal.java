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
    private LocalDateTime birthdate;

    private Zoo zoo;
    private WildlifeSanctuary sanctuary;

    public WildAnimal(String name, int year, int month, int day, int hour, int minute) {
        setName(name);
        setBirthdate(LocalDateTime.of(year,month,day,hour,minute));
    }
    public WildAnimal(String name, LocalDateTime birthdate) {
        setName(name);
        setBirthdate(birthdate);
    }

    public void setName(String name) {
        if (name == null){
            throw new NullPointerException("Name of the wild animal cannot be nullable!");
        } else if (name.isBlank()) {
            throw new IllegalArgumentException("Name of the wild animal cannot be blank!");}

        this.name = name;
    }

    public void setBirthdate(LocalDateTime possibleBirthDate) {
        if(possibleBirthDate==null)
            throw new NullPointerException("Birth date of wild animal cannot be null!");
        if(possibleBirthDate.isBefore(LocalDateTime.now()))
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
    public void addWildLifeSanctuary(Zoo zoo){
        if(zoo == null)
            throw new NullPointerException("Reference to zoo cannot be null!");

        if(NoReferences()){
            this.zoo = zoo;
            //Reverse Connection
            if(!zoo.containsWildAnimal(this)){
                zoo.addInhabitant(this);
            }
        }
    }

    //Association Animal-WildlifeSanctuary

    public WildlifeSanctuary getSanctuary() {
        return sanctuary;
    }

    /**
     * Adding the link in one of the XOR associations.
     * @param wildlifeSanctuary - where animal is going to live an rest
     */
    public void addWildLifeSanctuary(WildlifeSanctuary wildlifeSanctuary){
        if(wildlifeSanctuary == null)
            throw new NullPointerException("Reference to wildlife sanctuary cannot be null!");

        if(NoReferences()){
            this.sanctuary = wildlifeSanctuary;
            //Reverse Connection
            if(!wildlifeSanctuary.containsWildAnimal(this)){
                wildlifeSanctuary.addInhabitant(this);
            }
        }
    }

    /**
     * Association check, which returns false if one of the reference points to some object
     * @return If there are references to either zoo or wild life sanctuary.
     */
    public boolean NoReferences(){

        if(this.sanctuary!=null || this.zoo != null)
            return false;
        return true;
    }
}
