import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class CatInFile {
    public static void cat(String[] args) throws IOException {
        if (args.length < 1 ){ 
            return; 
        }
        
        BufferedReader r = new BufferedReader(
            new InputStreamReader(System.in));
        File file = new File(args[0]);
        file.createNewFile();
        String s = r.readLine();
        Files.writeString(Paths.get(file.toString()), s, StandardOpenOption.APPEND);
        // readAllBytes(Paths.get(args[0]));
    }
}