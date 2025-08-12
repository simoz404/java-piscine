import java.io.*;

public class CatInFile {
    public static void cat(String[] args) throws IOException {
        if (args.length < 1) {
            return;
        }

        try (InputStream in = System.in; FileOutputStream out = new FileOutputStream(args[0])) {
            byte[] buffer = new byte[8192];
            int bytesRead;

            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        }
    }
}