package unique_and_history;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * This class will be used to show a 'unique' constraint.
 */
public class Player {
    /**
     * (UniqueConstraintImplementation)This is a unique attribute
     */
    private String nickname;
    private String name;
    private int level;
    /**
     * (UniqueConstraintImplementation)Collection holding all values of unique attribute
     */
    private static Map<String, Player> classExtentMap = new HashMap<>();
    /**
     * (HistoryConstraintImplementation) Collection which will hold values for the Positions
     */
    private List<Position> positionsInGuildsWithHistory;

    private Player(String nickname, String name, int level) {

        this.name = name;
        this.level = level;
        setNickname(nickname); //In this setter we include adding to extent
        positionsInGuildsWithHistory = new LinkedList<>();

    }
    //A class method which is used first to check whether there is already an object
    public static Player CreatePlayer(String nickname, String name, int level){
        try {
            //Validation before calling the constructor for the all values
            checkNickname(nickname);
            checkName(name);
            checkLevel(level);

            return new Player(nickname,name,level);
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    /**
     * In this setter, I ensure that both nickname is sanitized, nickname as field is set, but also
     * object if it was previously instantiated, is removed from extentMap and added again with new nickname!
     * @param nickname - unique attribute
     */
    public void setNickname(String nickname) {
        checkNickname(nickname);
        String oldNickname = this.nickname;
        this.nickname = nickname;
        if(oldNickname !=null){
            classExtentMap.remove(oldNickname);
        }
        classExtentMap.put(nickname,this);
    }
    public static void checkNickname(String nickname){

        if(nickname == null)
            throw new NullPointerException("The nickname cannot be null!");
        if(nickname.isBlank())
            throw new IllegalArgumentException("The nickname cannot be blank!");
        //In this check, we will check uniqness of the Nickname attribute
        if(classExtentMap.get(nickname)!=null)
            throw new RuntimeException(String.format("There is already an Player with this unique Nickname: (%s) !",nickname));
    }

    public void setName(String name) {
        checkName(name);
        this.name = name;
    }
    public static void checkName(String name){
        if(name == null)
            throw new NullPointerException("The name cannot be null!");
        if(name.isBlank())
            throw new IllegalArgumentException("The name cannot be blank!");


    }
    public void setLevel(int level) {
        checkLevel(level);
        this.level = level;
    }
    public static void checkLevel (int level){
        if(level < 1 | level > 100)
            throw new IllegalArgumentException("The level cannot be greater than 100 or smaller than 1!");
    }

    public String getNickname() {
        return nickname;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }
    //(UniqueConstraintImplementation)
    public static List<String> getAllUniqueNicknames() {
        List<String> listOfUniqueNames = classExtentMap.entrySet().stream().map(x -> x.getKey()).collect(Collectors.toList());
        if(classExtentMap.size() != listOfUniqueNames.size()){
            throw new RuntimeException("Some key not unique!");
        }
        return listOfUniqueNames;
    }
    //(HistoryConstraintImplementation)
    public List<Position> getPositionsInGuildsWithHistory() {
        return new ArrayList<>(positionsInGuildsWithHistory);
    }


    public Position createPosition(String name, LocalDateTime startDate,Guild guild){
         return Position.CreatePosition( name,  startDate, this, guild);
    }
    /**
     * Method used to check whether from all position there is some current position
     */
    public boolean hasCurrentPosition(){
        if(positionsInGuildsWithHistory!=null & !positionsInGuildsWithHistory.isEmpty()){
            return positionsInGuildsWithHistory.stream().anyMatch(Position::isCurrentPositionOfPlayer);
        }
        return false;
    }
    public void linkPlayerToPosition(Position position){
        if(position!=null & position.getPlayer()==this & !positionsInGuildsWithHistory.contains(position)){
            positionsInGuildsWithHistory.add(position);
        }
    }
    //Dereference one position
    public void dereferencePosition(Position position){
        if(position !=null &  positionsInGuildsWithHistory.contains(position)){
            positionsInGuildsWithHistory.remove(position);
            position.deletePosition();
        }
    }

    /**
     * Removal method!
     */
    public void removePlayer(){
        //removing references
        for(int i=0;i<positionsInGuildsWithHistory.size()+1;i++){
            dereferencePosition(positionsInGuildsWithHistory.get(0));//We need to pass 0 as an index in loop, because gradually the positions are being removed, hence they are moved to the beginning of the association list!
        }
        //For the unique constraint removal (from extent)
        classExtentMap.remove(this.nickname);
        this.name=null;
        this.nickname=null;
        this.level=0;
    }
    @Override
    public String toString() {
        return "Player{" +
                "nickname='" + nickname + '\'' +
                ", name='" + name + '\'' +
                ", level=" + level +
                '}';
    }
}
