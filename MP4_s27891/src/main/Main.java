package main;

import attributes_constraints.Car;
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
        //AttributeConstraints();
        //2. For unique constraint
        UniqueConstraint();
        //3. For subset constraint:
        //SubsetConstraint();


        //5.History Constraint:
        HistoryConstraint();
        //6. XOR Constraint
        //XORConstraint();

        //7. Custom Business Constraint:
//        CustomBusinessConstraint();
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
            //1.Initialize
            Player player = Player.CreatePlayer("Bawar","Anna",1);
            Player player1 = Player.CreatePlayer("Bambi", "Mira",2);


            //Exception Cases:
            //1.Changing unique attribute (nickname) for one object, which the other has (Exception Raised!)
//            guildMember.setNickname("Bambi");
            //However if we change first Bambi then Bawar to Bambi there won't be a problem!
            player1.setNickname("Wizzy");
            player.setNickname("Bambi");
            //We can see all unique nicknames
            System.out.println(Player.getAllUniqueNicknames());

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
    public static void HistoryConstraint(){
        try {
            LocalDateTime dateTimeNow = LocalDateTime.now();
            System.out.println("Current default time: " + dateTimeNow);
            Player player = Player.CreatePlayer("Zizi", "Yana", 1);
            Guild guild = new Guild("Friendly guild");

            Position position = player.createPosition("Accountant", dateTimeNow.minusDays(14), guild);
            //We can see output true: It is current position until we add end date!
            System.out.println(position.isCurrentPositionOfPlayer());
            //(Exception!) Test if creating new position while one is occupied is throwing exception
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
//            position.setEndDate(dateTimeNow.minusDays(8));
            //But if we want to try it to day ago (which is old starting point of position_new, we wont cause an error!
            position.setEndDate(dateTimeNow.minusDays(9));
            System.out.println("State at the end!");
            System.out.println(position);
            System.out.println(position_new);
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

}

