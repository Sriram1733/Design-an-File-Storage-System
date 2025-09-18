public interface StorageStrategy {
    void save(File file);
    void delete(File file);
    String read(File file);
}
