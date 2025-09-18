import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Folder extends FileSystemItem{
    private List<FileSystemItem> items;

    public Folder(String name) {
        super(name);
        items = new ArrayList<>();
    }
    public void addItem(FileSystemItem item) {
        items.add(item);
        this.updatedAt = new Date();
    }

    public void removeItem(FileSystemItem item) {
        items.remove(item);
        this.updatedAt = new Date();
    }
    @Override
    public long getSize() {
        long total = 0;
        for(FileSystemItem item : items) {
            total += item.getSize();
        }
        return total;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Folder: " + name);
        for(FileSystemItem item : items) {
            item.display(indent + "  ");
        }
    }

    public List<FileSystemItem> getItems() {
        return items;
    }
}
