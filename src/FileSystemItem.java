import java.util.Date;

public abstract class FileSystemItem {
    protected String name;
    protected long size;
    protected Date createdAt;
    protected Date updatedAt;

    public FileSystemItem(String name) {
        this.name = name;
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    public abstract long getSize();
    public abstract void display(String indent);

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        this.updatedAt = new Date();
    }
}
