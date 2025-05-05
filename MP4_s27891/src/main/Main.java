package main;

import attributes_constraints.Car;
import unique.GuildMember;

import java.io.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String pathToSerializedFile = "data.ser";
        if(loadAll(pathToSerializedFile)){
            System.out.println("File interacted with!");
        }
        //Cases:
        //1. For Attribute Constraints
        //AttributeConstraints();
        //2. For unique constraint
        UniqueConstraint();

        writeToFile(pathToSerializedFile);
    }

    public static void AttributeConstraints(){
        try{
//            Proper Usage Case:
            Car car = new Car(25, "PL4200U");
            System.out.println("Created car:"+car);
            car.setMileage(50);
            System.out.println("With increased milage"+ car);
            car.setLicensePlate("JA3413K");
            System.out.println("With registered licencePlate"+car);


//            Case for invalid argument for mileage at instantiation (static constrain not satisfied!)
//            Car car = new Car(-1,"WT5211L");

//            Case for invalid format of license plate (static constraint not satisfied!)
//            Car car = new Car(10,"Ks123K");

//            Case for invalid argument for mileage, when we want to set mileage, but lower than it already is!
//                Car car = new Car(1,"WT3240J");
//                car.setMileage(2);
//                car.setMileage(1);
        }catch (IllegalArgumentException | NullPointerException e){
            e.printStackTrace();
        }catch (Exception e){
            System.out.println("A static constraint exception from format of license plate!");
            e.printStackTrace();
        }
    }
    public static void UniqueConstraint(){
        try{


            System.out.println(GuildMember.getAllUniqueNicknames());
            List<GuildMember> gmList = (List<GuildMember>) GuildMember.getAllInstances(GuildMember.class);
            //GuildMember glOld = gmList.get(0);
           // glOld.removeGuildMember();
//            glOld.setNickname("Bawar");
//            GuildMember guildMember = GuildMember.CreateGuildMember("Bawar","Ania",1);
//            System.out.println(GuildMember.getAllUniqueNicknames());
//            guildMember.setNickname("Jana");
//            GuildMember guildMember1 = GuildMember.CreateGuildMember("Bambi", "Mira",2);
            GuildMember.checkNickname("Bambi");
        }catch (Exception e){
            e.printStackTrace();
        }
    }


    //IO Extent

    /**
     * Loading from the File
     * @param path - to the Serialized file with all extents
     * @return whether the loading was successfully done or not!
     */
    static boolean loadAll(String path){
        File file = new File(path);
        try {
            //Reading from the file
            if (file.exists() && file.length() > 0) {
                Extentable.readExtents(new ObjectInputStream(new FileInputStream(file)));
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Problem with IO or Class has not been found");
            return false;
        }
        return true;
    }

    /**
     * Saving to the File
     * @param path - to the Serialized file with all extents
     */
    static void writeToFile(String path){
        File file = new File(path);
        try {
            Extentable.writeExtentsAndStaticFields(new ObjectOutputStream(new FileOutputStream(file)));
        } catch (IOException e) {
            System.out.println("Something went wrong with saving to a file!");
            e.printStackTrace();
        }
    }
}

