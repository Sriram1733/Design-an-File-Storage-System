import java.util.HashMap;
import java.util.Map;

public class FileStorageSystem {
    private static FileStorageSystem instance;
    private Map<String, User> users;

    private FileStorageSystem() {
        users = new HashMap<>();
    }

    public static FileStorageSystem getInstance() {
        if(instance == null) {
            instance = new FileStorageSystem();
        }
        return instance;
    }

    public void addUser(User user) {
        users.put(user.getUserId(), user);
    }

    public User getUser(String userId) {
        return users.get(userId);
    }
}
