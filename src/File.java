import java.util.Date;

public class File extends FileSystemItem{
    private String content;

    public File(String name, String content) {
        super(name);
        this.content = content;
        this.size = content.length();
    }

    @Override
    public long getSize() {
        return size;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "File: " + name + " (" + size + " bytes)");
    }

    public String read() {
        return content;
    }

    public void write(String content) {
        this.content = content;
        this.size = content.length();
        this.updatedAt = new Date();
    }
}
