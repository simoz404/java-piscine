import java.io.*;

public class CatInFile {
    public static void cat(String[] args) throws IOException {
        if (args.length < 1) {
            return;
        }

        try (InputStream in = System.in; FileOutputStream out = new FileOutputStream(args[0])) {
            int bytes;
            while ((bytes = in.read()) != -1) {
                out.write(bytes);
            }
        }
    }
}