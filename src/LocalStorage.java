public class LocalStorage implements StorageStrategy{
    @Override
    public void save(File file) {
        System.out.println("Saving file locally: " + file.getName());
    }

    @Override
    public void delete(File file) {
        System.out.println("Deleting file locally: " + file.getName());
    }

    @Override
    public String read(File file) {
        return file.read();
    }
}
