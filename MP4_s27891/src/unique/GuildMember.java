package unique;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
    //Collection holding all values of unique attribute
    private static Set<String> allUniqueNicknames = new HashSet<>();

    private GuildMember(String nickname, String name, int level) {
        super();
        allUniqueNicknames.add(nickname);
        this.nickname = nickname;
        this.name = name;
        this.level = level;

    }
    //A class method which is used first to check whether there is already an object
    public static GuildMember CreateGuildMember(String nickname, String name, int level){
        try {
            UniqueSetterLoader();
            //Validation before calling the constructor for the all values
            checkNickname(nickname);
            checkName(name);
            checkLevel(level);

            return new GuildMember(nickname,name,level);
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }


    public void setNickname(String nickname) {
        checkNickname(nickname);
        String oldNickname = this.nickname;
        this.nickname = nickname;
        if(oldNickname !=null){
            allUniqueNicknames.remove(oldNickname);
        }
    }
    public static void checkNickname(String nickname){
        //We need to call this to load a set
        UniqueSetterLoader();
        if(nickname == null)
            throw new NullPointerException("The nickname cannot be null!");
        if(nickname.isBlank())
            throw new IllegalArgumentException("The nickname cannot be blank!");
        //In this check, we will check uniqness of the Nickname attribute
        if(!allUniqueNicknames.isEmpty() & allUniqueNicknames.contains(nickname))
            throw new RuntimeException(String.format("There is already an Guild Member with this unique Nickname: (%s) !",nickname));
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

    public static Set<String> getAllUniqueNicknames() {
        UniqueSetterLoader();
        return new HashSet<>(allUniqueNicknames);
    }
    public void removeGuildMember(){
        removeFromExtent();
    }
    @Override
    protected void removeFromExtent() {
        super.removeFromExtent();
        UniqueSetterLoader();
        allUniqueNicknames.remove(this.nickname);

    }

    /**
     * This method is only to ensure, that if the values aren't loaded after running again, the programme will reload values of nicknames to the set.
     */
    private static void UniqueSetterLoader(){
        List<GuildMember> extent = (List<GuildMember>) GuildMember.getAllInstances(GuildMember.class);
    if(extent!=null){
        boolean ifValuesAreNotYetLoadedIntoSet = extent.size() > allUniqueNicknames.size();

        if(ifValuesAreNotYetLoadedIntoSet){
            for (GuildMember guildMember : extent){
                allUniqueNicknames.add(guildMember.getNickname());
            }
        }
    }
    }
    @Override
    public String toString() {
        return "GuildMember{" +
                "nickname='" + nickname + '\'' +
                ", name='" + name + '\'' +
                ", level=" + level +
                '}';
    }
}
