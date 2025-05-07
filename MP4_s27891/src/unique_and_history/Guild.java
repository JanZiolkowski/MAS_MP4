package unique_and_history;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
//TODO: IDEA FOR ORDERED HERE?
public class Guild {
    private String name;
    /**
     * This attribute is going to hold positions with their history for their guild.
     */
    private List<Position> positionsWithHistory;

    public Guild(String name) {
        setName(name);
        positionsWithHistory=new LinkedList<>();
    }

    public void setName(String name) {
        if (name == null){
            throw new NullPointerException("The reference to name of guild cannot be nullable!");
        } else if (name.isBlank()) {
            throw new IllegalArgumentException("The value of name for guild cannot be blank!");}
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Position> getPositionsWithHistory() {
        return new ArrayList<>(positionsWithHistory);
    }

    public Position createPosition(String name, LocalDateTime startDate, Player player){
        return Position.CreatePosition( name,  startDate, player, this);
    }
    public void linkGuildToPosition(Position position){
        if(position!=null & position.getGuild()==this & !positionsWithHistory.contains(position)){
            positionsWithHistory.add(position);
        }
    }

    //Dereference one position
    public void dereferencePosition(Position position){
        if(position !=null &  positionsWithHistory.contains(position)){
            positionsWithHistory.remove(position);
            position.deletePosition();
        }
    }
}
