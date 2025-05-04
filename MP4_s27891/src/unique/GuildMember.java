package unique;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import main.Extentable;

/**
 * This class will be used to show a 'unique' constraint.
 * Due to my general implementation, this class will be overriding methods from main.Extentable.
 */
public class GuildMember extends Extentable implements Serializable {
    //This is a unique attribute
    String nickname;
    //This will be an extent for this class, which for saving/retrival
    private static Map<String,GuildMember> classExtentMap = new HashMap<>();


}
