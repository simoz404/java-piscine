import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;

public class FileSearch {
    public static String searchFile(String fileName) {
        Path startPath = Paths.get("documents");
        AtomicReference<String> pRef = new AtomicReference<>(null);
        try (Stream<Path> pathStream = Files.walk(startPath)) {
            pathStream.forEach(path -> {
                String pathString = path.toString();
                
                if (pathString.contains(fileName)) {
                    //or just return pathstring
                    pRef.set(pathString);
                }
             });
        } catch (IOException e) {
            return null;
        }
        String p = pRef.get();
        return p;
    }
}