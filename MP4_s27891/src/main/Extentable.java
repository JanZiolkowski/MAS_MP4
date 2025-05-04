package main;

import java.io.*;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

public abstract class Extentable implements Serializable {
    private static Map<Class, List<Extentable>> allExtents = new Hashtable<>();

    /**
     * This is a superclass, in which there are proper implementation mechanisms for storing and initializing the class extents.
     * Moreover, here is a mechanism, which sets from saved data in file the class attribute fullHealth of the class NPC and if there is no data found, it is set to default value.
     */
    public Extentable() {
        //First I fetch class
        Class theClass = this.getClass();

        List<Extentable> extent = null;

        if(allExtents.containsKey(theClass)) {
            // An extent of this class already exist
            extent = allExtents.get(theClass);
        }
        else {
            // An extent does not exist-create a new one
            extent = new ArrayList();
            allExtents.put(theClass, extent);
        }
        addInstanceInConstructor(extent);
    }

    /**
     * I moved this snipped code to separate method, so I could override it when it comes to implementing my custom extent.
     */
    protected void addInstanceInConstructor(List<Extentable> extent){
        extent.add(this);
    }

    /**
     * Basic removal mechanism for removing an instance from extent
     */
    protected void removeFromExtent(){
        Class theClass = this.getClass();
        List<Extentable> extent = null;

        if(allExtents.containsKey(theClass)) {
            // An extent of this class already exist
            extent = allExtents.get(theClass);
        }
        else {
            // An extent does not exist-create a new one
            extent = new ArrayList();
            allExtents.put(theClass, extent);
        }
        if(extent.contains(this)){
            extent.remove(this);
        }
    }
    public static List<? extends Extentable> getAllInstances(Class classArgument){
        List<Extentable> extentables=allExtents.get(classArgument);
        if(extentables == null){
            return null;
        }else{
            //I return copy of extent
            return new ArrayList<>(extentables);}
    }
    /**
    *SAVE METHOD TO FILE PROGRAMME
     */
    public static void writeExtentsAndStaticFields(ObjectOutputStream stream) throws IOException {

        if(!allExtents.isEmpty()) {
            stream.writeObject(allExtents);}
    }
    /**
    *READ METHOD FROM FILE TO PROGRAMME
     */
    public static void readExtents(ObjectInputStream stream) throws IOException, ClassNotFoundException {
        try{try {
            Map<Class, List<Extentable>> allExtentsFromFile = (Map<Class, List<Extentable>>) stream.readObject();
            allExtents = allExtentsFromFile;
        }catch (EOFException e){
            System.out.println("The file for previous run save is empty");
        }
        }catch (Exception ex){
            System.out.println("Something went wrong with reading from file...");
            ex.printStackTrace();

        }

    }
}


