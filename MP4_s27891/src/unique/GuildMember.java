package unique;
import java.io.Serializable;
import java.util.List;
import main.Extentable;

/**
 * This class will be used to show a 'unique' constraint.
 * Due to my general implementation, this class will be overriding methods from main.Extentable.
 */
public class GuildMember extends Extentable implements Serializable {
    //This is a unique attribute
    private String nickname;
    //This will be an extent for this class, which for saving/retrival
    private String name;
    private int level;

    public GuildMember(String nickname, String name, int level) {
        super(nickname);
        this.nickname = nickname;
        this.name = name;
        this.level = level;

    }

    @Override
    protected void addInstanceInConstructor(List<Extentable> extent) {
        if((extent.stream().filter(e -> e instanceof GuildMember).map(e -> (GuildMember) e).anyMatch(x -> x.getNickname().equals(this.nickname) ))){
            throw new RuntimeException("There is already present object with unique nickname!");
        }else{
            //If there is no other instance with that value of nickname found, then it can be safely added to extend!
            extent.add(this);
        }
    }

    public void setNickname(String nickname) {
        if(nickname == null)
            throw new NullPointerException("The nickname cannot be null!");
        if(nickname.isBlank())
            throw new IllegalArgumentException("The nickname cannot be blank!");

        this.nickname = nickname;
    }

    public void setName(String name) {
        if(name == null)
            throw new NullPointerException("The name cannot be null!");
        if(name.isBlank())
            throw new IllegalArgumentException("The name cannot be blank!");
        this.name = name;
    }

    public void setAge(int level) {
        if(level < 1 | level > 100)
            throw new IllegalArgumentException("The level cannot be greater than 100 or smaller than 1!");
        this.level = level;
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
}
