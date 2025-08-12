import java.io.*;

public class Cat {
    public static void cat(String[] args) throws IOException {
        if (args.length != 1) {
                return;
        }
       try (InputStream in = new FileInputStream(args[0])) {
            int b;
            while ((b = in.read()) != -1) {
                System.out.write(b);
            }
        }
    }
}