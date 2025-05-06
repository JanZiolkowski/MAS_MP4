package xor;

import java.util.LinkedList;
import java.util.List;

public class Zoo {
    private String name;
    private String country;
    private List<WildAnimal> exhibits;

    public Zoo(String name, String country) {
        setName(name);
        setCountry(country);
        exhibits = new LinkedList<>();
    }

    public void setName(String name) {
        if (name == null){
            throw new NullPointerException("Name of the zoo cannot be nullable!");
        } else if (name.isBlank()) {
            throw new IllegalArgumentException("Name of the zoo cannot be blank!");}
        this.name = name;
    }

    public void setCountry(String country) {
        if (name == null){
            throw new NullPointerException("Name of the country cannot be nullable!");
        } else if (name.isBlank()) {
            throw new IllegalArgumentException("Name of the country cannot be blank!");}
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }
    //Association Animal-Zoo
    /**
     Method for adding link Animal-Zoo with the checks for XOR conditions.
     */
    public void addExhibit(WildAnimal wildAnimal) throws MutuallyExclusiveAssociationException {
        if(wildAnimal == null)
            throw new NullPointerException("Reference to animal cannot be null!");
        if(wildAnimal.isInSanctuary()){ //Animal cannot be in Sanctuary
            throw new MutuallyExclusiveAssociationException("Animal is already present in different sanctuary, so we cannot add it to the Zoo!");
        } else if (wildAnimal.isInZoo() & wildAnimal.getZoo()!=this) { //Animal cannot be in another Zoo
            throw new MutuallyExclusiveAssociationException("The Zoo in which aleady is the animal is different!");
            //Before adding wild animal we check whether we are not duplicating references to the same object
        }else if(!containsWildAnimal(wildAnimal)){
            exhibits.add(wildAnimal);
            if(!wildAnimal.isInZoo()){ //Reverse link mechanism: only when we don't have a reverse referencer in wild animal (because for example we invoked this method first)
                wildAnimal.addZoo(this);
            }
        }else{
            throw new MutuallyExclusiveAssociationException("We cannot add this animal to the Zoo, because he is already there!");
        }
    }

    /**
     * Method for removal of the association between animal and zoo.
     * @param wildAnimal - a reference to removed animal for zoo
     */
    public void removeExhibit(WildAnimal wildAnimal){
        if(wildAnimal == null)
            throw new NullPointerException("Reference to animal cannot be null!");
        if(containsWildAnimal(wildAnimal)){
            exhibits.remove(wildAnimal);
            //Reverse Removal Mechanism:
            if(wildAnimal.getZoo()==this){
                wildAnimal.removeZoo();
            }
        }else{
            throw new IllegalArgumentException("There is no such animal in the Sanctuary!");
        }
    }

    public boolean containsWildAnimal(WildAnimal wa){
        return this.exhibits.contains(wa);
    }
    public List<WildAnimal> getExhibits() {
        return new LinkedList<>(exhibits);
    }

    @Override
    public String toString() {
        return "Zoo{" +
                "name='" + name + '\'' +
                ", country='" + country + '\'' +
                '}';
    }
}
