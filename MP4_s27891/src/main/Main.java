package main;

import attributes_constraints.Car;
import subset.Faith;
import subset.Human;
import unique.GuildMember;
import xor.WildAnimal;
import xor.WildlifeSanctuary;
import xor.Zoo;

import java.io.*;
import java.time.LocalDateTime;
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
        //3. For subset constraint:
        //SubsetConstraint();

        //4. Custom Business Constraint:
//        CustomBusinessConstraint();
        //5. XOR Constraint
        //XORConstraint();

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
            //1.Initialize - Remember this class is persitence,so uncomment, run , comment to save initialize and have them persitensly saved in extent:
            /*GuildMember guildMember = GuildMember.CreateGuildMember("Bawar","Ania",1);
            GuildMember guildMember1 = GuildMember.CreateGuildMember("Bambi", "Mira",2);*/

            System.out.println(GuildMember.getAllUniqueNicknames());
            List<GuildMember> gmList = (List<GuildMember>) GuildMember.getAllInstances(GuildMember.class);
            //Exception Cases:
            //1.Changing Name for one object, which the other has
            GuildMember.checkNickname("Bambi");
            

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void SubsetConstraint(){
        try{

            //1. Arrange proper
            Human human = new Human("Andrew","Smith");
            Human human1 = new Human("Alice","Smithness");
            Human human2 = new Human("John","Low");
            Faith faith = new Faith("Buddism",false);

            //1.1.a Link believers

            faith.addBeliver(human);
            human1.addFaith(faith);
            human2.addFaith(faith);

            //1.2 Link priests

            faith.addPriest(human1);
            human2.addManagedFaith(faith);


            //From Human side check
            System.out.println(human);
            System.out.println(human1);
            System.out.println(human2);
            //From Faith side
            int i = 1;
            System.out.println("Believers");
            for (Human believer: faith.getBelievers()){
                System.out.println((i++)+" believer : name="+believer.getName()+" ;surname="+believer.getSurname());
            }
            System.out.println("Priests");
            i=1;
            for (Human believer: faith.getPriests()){
                System.out.println((i++)+" priest : name="+believer.getName()+" ;surname="+believer.getSurname());
            }
            //1.3 Act and Assert -> Removal mechanism exceptions

            //1.3.a Removing the faith from human side as which is also managed faith:
            //human1.removeFaith();

            //1.3.b Removing the believer from faith side where human is priest:
            //faith.removeBeliever(human2);

            //1.4 Correct demotion from priesthood and then removal of the belief
            System.out.println("Removal of faith\nState 1\t"+human2);
            human2.removeManagedFaith();
            System.out.println("State 2\t"+human2);
            human2.removeFaith();
            System.out.println("State 3\t"+human2);

            //1.5 Wrong linking, where we don't have a human as a believer, but we want to have him as a priest:
            //1.5.a From Human side (when he doesn't belief)
//                human2.addManagedFaith(faith);
            //1.5.b From faith side (when he is not believer of a faith
//                faith.addPriest(human2);
            //1.5.c When there is different religion as belief and in argument to managed Faith
/*            Faith faith1 = new Faith("Christianity",true);
            human2.addFaith(faith1);
            human2.addManagedFaith(faith);*/
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void CustomBusinessConstraint(){
        try {
            Human human;
            //1. First case -> Error: When we have exception of wrongly done attributes in constructor!
//            human = new Human("Jan", "Jan");

            //Initialization of human variable shared between 2nd and 3rd case:
            human = new Human("Jan","Ziolkowski");
            //2. Second case -> Error: When we try to set same name or surname as object has (uncomment either a) or b) to check subcase!)

            //a) using setter for name with the argument the same as current surname
            //human.setName("Ziolkowski");
            //b) using setter for surname with the argument the same as current name
            //human.setSurname("Jan");

            //3. Just regex rule, which is that name or either surname needs to start with capital letter and at least has 3 characters in total and of course only letters are enabled
            //a)Too short name
            //human.setName("Wa");
            //b)No capital letter
            //human.setSurname("zas");

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void XORConstraint(){
        try{
            //Arrange
            WildAnimal monkey = new WildAnimal("Poppy","Monkey",2018,5,3,12,43);
            WildAnimal chimpanzee = new WildAnimal("Kong","Chimpanzee", LocalDateTime.now().minusMonths(5));
            Zoo warsawZoo = new Zoo("Warsaw Zoo","Poland");
            WildlifeSanctuary brazilSanctuary = new WildlifeSanctuary("Amazon Sanctuary","Brazil");
            //Act
            //Adding both animals to warsawZoo in 2 different ways
            monkey.addZoo(warsawZoo);
            warsawZoo.addExhibit(chimpanzee);
            //Displaying that they are in warsawZoo
            System.out.println("Animals in "+warsawZoo+" :");
            warsawZoo.getExhibits().forEach(x -> System.out.println(x));

            //For now let's transfer chimpanzee to sanctuary:
            //First we remove reference
            chimpanzee.removeZoo();

            brazilSanctuary.addInhabitant(chimpanzee); // or chimpanzee.addWildLifeSanctuary(brazilSanctuary);

            System.out.println("Animals in sanctuary "+brazilSanctuary+" :");
            brazilSanctuary.getInhabitants().forEach(x -> System.out.println(x));

            //Exceptions Cases Testing
            //1. I want to reassign monkey to sanctuary, but it is still in association with Zoo, hence there will be an custom exception raised!
//            monkey.addWildLifeSanctuary(brazilSanctuary);
            //2. The same for chimpanzee, but other way round, however exception is the same custom type (MutuallyExclusiveAssociationException), but the message is different
//            chimpanzee.addZoo(warsawZoo);
            //1b and 2b This exceptions also will be raised if we try to add from zoo or sanctuary side!
            //1b method on sanctuary
//            brazilSanctuary.addInhabitant(monkey);
            //2b method on zoo
//            warsawZoo.addExhibit(chimpanzee);

            //3. Moreover, If animal is already at a place (either Zoo or Sanctuary) , he there will be an exception (illegalargumentexception raised if we want to link it again
            //So each of those 4 calls will cause exceptions:
//            monkey.addZoo(warsawZoo);
//            warsawZoo.addExhibit(monkey);
//            chimpanzee.addWildLifeSanctuary(brazilSanctuary);
//            brazilSanctuary.addInhabitant(chimpanzee);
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

