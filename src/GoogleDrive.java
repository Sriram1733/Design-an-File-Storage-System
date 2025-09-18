public class GoogleDrive {
    public static void main(String[] args) {
        FileStorageSystem system = FileStorageSystem.getInstance();

        StorageStrategy localStorage = new LocalStorage();
        User user = new User("u1", "Sriram", "sriram@example.com", 100000, localStorage);
        system.addUser(user);

        File file1 = new File("file1.txt", "Hello Google Drive");
        user.uploadFile(file1);

        Folder folder1 = new Folder("MyFolder");
        File file2 = new File("file2.txt", "Inside Folder");
        folder1.addItem(file2);
        user.createFolder(folder1);

        user.displayRootItems();
    }
}