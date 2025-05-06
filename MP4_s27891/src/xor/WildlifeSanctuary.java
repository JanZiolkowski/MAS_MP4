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
    public List<WildAnimal> getInhabitants() {
        return new LinkedList<>(inhabitants);
    }
    public void addInhabitant(WildAnimal animal){

    }
    public boolean containsWildAnimal(WildAnimal wa){
        return this.inhabitants.contains(wa);
    }
}
