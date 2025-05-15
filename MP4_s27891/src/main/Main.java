package main;

import attributes_constraints_and_ordered.Car;
import subset.Faith;
import subset.Human;
import unique_and_history.Guild;
import unique_and_history.Player;
import unique_and_history.Position;
import xor.WildAnimal;
import xor.WildlifeSanctuary;
import xor.Zoo;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        //Cases:
        //1. For Attribute Constraints
        System.out.println("\n1. For Attribute Constraints:-------------------------");
        AttributeConstraints();
        System.out.println("\n2. For unique constraint-----------------------------");
        //2. For unique constraint
        UniqueConstraint();
        //3. For subset constraint:
        System.out.println("\n3. For subset constraint:-------------------------");
        SubsetConstraint();

        System.out.println("\n4. For ordered constraint:-------------------------");
        OrderedConstraint();
        System.out.println("\n5. For history constraint with custom constraint:-------------------------");
        HistoryConstraintWithCustomBusiness();
        //6. XOR Constraint
        System.out.println("\n6. For XOR constraint:-------------------------");
        XORConstraint();


    }

    public static void AttributeConstraints(){
        try{
//            Proper Usage Case:
            Car car = new Car(0, "PL4200U");
            System.out.println("Created car:"+car);
            System.out.println("Setting new milage to 50!");
            car.setMileage(50);
            System.out.println("With increased milage: \t"+ car);
            System.out.println("Reregistering license plate to JA3413K...");
            car.setLicensePlate("JA3413K");
            System.out.println("With registered licencePlate: \t"+car);
            System.out.println("");

/*       //   Exception Block (Do not uncomment, if only positive cases!)
//            Case for invalid argument for mileage at instantiation (static constrain not satisfied!)
            Car car = new Car(-1,"WT5211L");

//            Case for invalid format of license plate (static constraint not satisfied!)
            Car car = new Car(10,"Ks123K");

//            Case for invalid argument for mileage, when we want to set mileage, but lower than it already is!
                Car car = new Car(1,"WT3240J");
                car.setMileage(2);
                car.setMileage(1);*/
        }catch (IllegalArgumentException | NullPointerException e){
            e.printStackTrace();
        }catch (Exception e){
            System.out.println("A static constraint exception from format of license plate!");
            e.printStackTrace();
        }
    }
    public static void UniqueConstraint(){
        try{
            //1.Initialize
            Player player = Player.CreatePlayer("Bawar","Anna",1);
            Player player1 = Player.CreatePlayer("Bambi", "Mira",2);
            System.out.println("We create two players:\n"+player+"\n"+player1);

            System.out.println("However, we cannot change to Annas nickname to Bambi, because we would get an exception. However we could first change Mira's and then Anna's:");
            player1.setNickname("Wizzy");
            System.out.println("Mira with new nickname: "+ player1);
            player.setNickname("Bambi");
            System.out.println("And Anna with old Mira's nickname: "+player);
            //We can see all unique nicknames
            System.out.println("Final unique nicknames: "+Player.getAllUniqueNicknames());

            //2. Of course we cannot instantiate new object with those nicknames in useL
//            Player newPlayer = Player.CreateGuildMember("Wizzy","Jan",5);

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
            System.out.println("Before believing:");
            System.out.println(human);
            System.out.println(human1);
            System.out.println(human2);
            //1.1.a Link believers
            System.out.println("\nAwakaning of faith!");
            faith.addBeliver(human);
            human1.addFaith(faith);
            human2.addFaith(faith);
            System.out.println(human);
            System.out.println(human1);
            System.out.println(human2);
            //1.2 Link priests
            System.out.println("\nSome are getting promoted to priests!");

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
            //human1.removeFaith(); //Don't uncomment code in places if you want only positive cases!

            //1.3.b Removing the believer from faith side where human is priest:
            //faith.removeBeliever(human2); //Don't uncomment code in places if you want only positive cases!

            //1.4 Correct demotion from priesthood and then removal of the belief
            System.out.println("Slowly John starts to question his faith:\nState 1 - priest:\t"+human2);
            human2.removeManagedFaith();
            System.out.println("State 2 - believer:\t"+human2);
            human2.removeFaith();
            System.out.println("State 3 - again atheist:\t"+human2);

            //1.5 Wrong linking, where we don't have a human as a believer, but we want to have him as a priest:
            //1.5.a From Human side (when he doesn't belief)
//                human2.addManagedFaith(faith); //Don't uncomment code in places if you want only positive cases!
            //1.5.b From faith side (when he is not believer of a faith
//                faith.addPriest(human2); //Don't uncomment code in places if you want only positive cases!
            //1.6 Reconversion
            Faith faith1 = new Faith("Christianity",true); //Don't uncomment code in places if you want only positive cases!
            human2.addFaith(faith1);
            System.out.println("John reconverts to christianity: "+human2);
            human2.addManagedFaith(faith1);
            System.out.println("Then he becomes the priest: "+human2);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public static void OrderedConstraint(){
        try{
        System.out.println("In attribute constraint representation we added to extent of Car one car and modified it!\n Let's check!");
        System.out.println(Car.getExtentCars());
        System.out.println("Let us create more cars and while doing that change their mileage!");
            System.out.println("Adding more cars...");
        Car car1 = new Car(69,"AW1234P");
        Car car = new Car(4,"PW3712L");
        Car car2 = new Car(79,"ZW2314W");
            System.out.println("Extent: "+Car.getExtentCars());
            System.out.println("Let's see sorted version of extent:\n"+ Car.getCarsSortedByMilage());
            System.out.println("Let's modify all of cars mileage...");
            car1.setMileage(89);
            car.setMileage(28);
            Car.getExtentCars().get(0).setMileage(51);
            car2.setMileage(81);
            System.out.println("Again unsorted extent:\t" + Car.getExtentCars());
            System.out.println("And sorted one:\t"+ Car.getCarsSortedByMilage());
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public static void HistoryConstraintWithCustomBusiness(){
        try {
            LocalDateTime dateTimeNow = LocalDateTime.now();
            System.out.println("Current default time: " + dateTimeNow);
            Player player = Player.CreatePlayer("Zizi", "Yana", 1);
            Guild guild = new Guild("Friendly guild");

            Position position = player.createPosition("Accountant", dateTimeNow.minusDays(14), guild);
            //We can see output true: It is current position until we add end date!
            System.out.println("\tIs the position current?\t"+ position.isCurrentPositionOfPlayer());
            System.out.println("\tIt is because we didn't defined our endDate yet: "+ position.getEndDate());
            //(Exception!) Negative Test if creating new position while one is occupied is throwing exception
            //Position position_exception = guild.createPosition("Accountant", LocalDateTime.now(), player);

            //However if we set end date
            position.setEndDate(dateTimeNow.minusDays(10));
            //And create again it works!
            Position position_new = guild.createPosition("Guard", dateTimeNow.minusDays(9), player);

            //Let's look at our objects:
            System.out.println(position);
            System.out.println(position_new);
            //We see that in new position we don't have end date, so this is our new current position
            position_new.setStartDate(dateTimeNow.minusDays(8));
            position_new.setEndDate(dateTimeNow.minusDays(6));
            System.out.println("Afer change of start date and end date:\t"+position_new);
            //(Exception!)Here we will want to move first position endDate to the future, but we overlapped with the start date of position_new hence we get an exception!
//            position.setEndDate(dateTimeNow.minusDays(8)); //Don't uncomment code in places if you want only positive cases!
            //But if we want to try it to day ago (which is old starting point of position_new, we wont cause an error!
            position.setEndDate(dateTimeNow.minusDays(9));
            System.out.println("State at the end!");
            System.out.println(position);
            System.out.println(position_new);
            System.out.println("Let's remove the position of Accountant and then Guard:");
            System.out.println("references inside player before:" + player.getPositionsInGuildsWithHistory() + " and guild:" + guild.getPositionsWithHistory());
            System.out.println("Dereference from player side...");
            player.dereferencePosition(position);
            System.out.println("references inside player after first position removal:" + player.getPositionsInGuildsWithHistory() + " and guild:" + guild.getPositionsWithHistory());
            System.out.println("Dereference from Guild side...");
            guild.dereferencePosition(position_new);
            System.out.println("references inside player after two removals:" + player.getPositionsInGuildsWithHistory() + " and guild:" + guild.getPositionsWithHistory());
            System.out.println("Let's see references to those removed objects!");
            System.out.println(position_new);
            System.out.println(position);
            System.out.println("\n Let's assign roles again, but different ones and maybe with different dates (for example this represents that we need to load older unsaved data or reload ");
            //This is third way, bu invoking static method
            Position position1 = Position.CreatePosition("Builder",dateTimeNow.minusMonths(1),player,guild);
            position1.setEndDate(dateTimeNow.minusDays(20));
            Position position2 = Position.CreatePosition("Manager Builder",dateTimeNow.minusDays(19).minusHours(23).minusMinutes(58),player,guild);
            System.out.println("Let's see players positions: "+ player.getPositionsInGuildsWithHistory());
            System.out.println("However, I will now delete whole player object, with dereferencing all Positions and deleting their content:");
            player.removePlayer();
            System.out.println(player);
            System.out.println(position1);
            System.out.println(position2);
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
            System.out.println("New Animals");
            System.out.println("1)\t"+monkey);
            System.out.println("2)\t"+chimpanzee);
            System.out.println("\t Zoo: "+warsawZoo);
            System.out.println("\tSanctuary: "+brazilSanctuary);
            //Act
            //Adding both animals to warsawZoo in 2 different ways
            System.out.println("Assigning animals to Zoo...");
            monkey.addZoo(warsawZoo);
            warsawZoo.addExhibit(chimpanzee);
            //Displaying that they are in warsawZoo
            System.out.println("Animals in "+warsawZoo+" :");

            warsawZoo.getExhibits().forEach(x -> System.out.println("\t"+x));

            //For now let's transfer chimpanzee to sanctuary:
            //First we remove reference
            System.out.println("Removing from Zoo...");
            chimpanzee.removeZoo();
            System.out.println("Assigning to the sanctuary....");
            brazilSanctuary.addInhabitant(chimpanzee); // or chimpanzee.addWildLifeSanctuary(brazilSanctuary);

            System.out.println("Displaying again Animals in "+warsawZoo+" :");

            warsawZoo.getExhibits().forEach(x -> System.out.println("\t"+x));

            System.out.println("Animals in "+brazilSanctuary+" :");

            brazilSanctuary.getInhabitants().forEach(x -> System.out.println("\t"+x));

            //Exceptions Cases Testing //Don't uncomment code in places if you want only positive cases!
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

}

