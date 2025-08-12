import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileManager {
    public static void createFile(String fileName, String content) throws IOException {
        File f = new File(fileName);
        f.createNewFile();
        FileOutputStream out = new FileOutputStream(f);
        byte[] bytes = content.getBytes();
        out.write(bytes);
    }
    public static String getContentFile(String fileName) throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(fileName)));
        return content;
    }
    public static void deleteFile(String fileName) {
        File f = new File(fileName);
        f.delete();
    }
}