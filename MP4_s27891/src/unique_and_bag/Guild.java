package unique_and_bag;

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
        return positionsWithHistory;
    }
}
