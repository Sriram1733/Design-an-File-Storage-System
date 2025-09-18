import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String name;
    private String email;
    private long storageQuota;
    private List<FileSystemItem> rootItems;
    private StorageStrategy storageStrategy;

    public User(String userId, String name, String email, long storageQuota, StorageStrategy storageStrategy) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.storageQuota = storageQuota;
        this.storageStrategy = storageStrategy;
        rootItems = new ArrayList<>();
    }

    public void uploadFile(File file) {
        rootItems.add(file);
        storageStrategy.save(file);
    }

    public void createFolder(Folder folder) {
        rootItems.add(folder);
    }

    public void displayRootItems() {
        for(FileSystemItem item : rootItems) {
            item.display("");
        }
    }

    public String getUserId() {
        return userId;
    }
}
