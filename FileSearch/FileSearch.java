import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class FileSearch {
    public static String searchFile(String fileName) {
        Path startPath = Paths.get("document");
        try (Stream<Path> pathStream = Files.walk(startPath)) {
            if (pathStream.toString().contains(fileName)) {
                return pathStream.toString();
            }
        } catch (IOException e) {
            return null;
        }
        return null;
    }
}