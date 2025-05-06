package xor;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class WildlifeSanctuary {
    private String name;
    private String country;
    private List<WildAnimal> inhabitants;

    public WildlifeSanctuary(String name, String country) {
        setName(name);
        setCountry(country);
        inhabitants = new LinkedList<>();
    }

    public void setName(String name) {
        if (name == null){
            throw new NullPointerException("Name of the wildlife reserve cannot be nullable!");
        } else if (name.isBlank()) {
            throw new IllegalArgumentException("Name of the wildlife reserve cannot be blank!");}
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
    //Association Animal-WildlifeSanctuary
    /**
    Method for adding link WildAnimal - Wildlife sanctuary with checking the conditions for XOR
     */
    public void addInhabitant(WildAnimal wildAnimal) throws MutuallyExclusiveAssociationException {
        if(wildAnimal == null)
            throw new NullPointerException("Reference to animal cannot be null!");
        if(wildAnimal.isInZoo()){//Animal can't be in a Zoo when we want to place him in a Sanctuary
            throw new MutuallyExclusiveAssociationException("We cannot add animal to the sanctuary, because it is already in a Zoo");
        } else if (wildAnimal.isInSanctuary() & wildAnimal.getSanctuary()!=this) { //The sanctuary musn't be different than those we add!
            throw new MutuallyExclusiveAssociationException("Animal is already present in different sanctuary!");
            //Before adding wild animal we check whether we are not duplicating references to the same object
        }else if(!containsWildAnimal(wildAnimal)){
            inhabitants.add(wildAnimal);
            if(!wildAnimal.isInSanctuary()){ //Reverse link reference mechanism for adding the reference in wild animal to the sanctuary!
                wildAnimal.addWildLifeSanctuary(this);
            }
        }else{
            throw new MutuallyExclusiveAssociationException("We cannot add this animal to the Sanctuary, because he is already there!");
        }
    }

    /**
     * Method for removal of the association between animal and sanctuary.
     * @param wildAnimal - a reference to removed animal for sanctuary
     */
    public void removeInhabitant(WildAnimal wildAnimal){
        if(wildAnimal == null)
            throw new NullPointerException("Reference to animal cannot be null!");
        if(containsWildAnimal(wildAnimal)){
            inhabitants.remove(wildAnimal);
            //Reverse Removal Mechanism:
            if(wildAnimal.getSanctuary()==this){
                wildAnimal.removeWildLifeSanctuary();
            }
        }else{
            throw new IllegalArgumentException("There is no such animal in the Sanctuary!");
        }
    }
    public boolean containsWildAnimal(WildAnimal wa){
        return this.inhabitants.contains(wa);
    }
    public List<WildAnimal> getInhabitants() {
        return new LinkedList<>(inhabitants);
    }

    @Override
    public String toString() {
        return "WildlifeSanctuary{" +
                "name='" + name + '\'' +
                ", country='" + country + '\'' +
                '}';
    }
}
