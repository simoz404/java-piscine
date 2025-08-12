import java.io.*;

public class CatInFile {
    public static void cat(String[] args) throws IOException {
        if (args.length < 1 ){ 
            return; 
        }
        
        // BufferedReader r = new BufferedReader(
        // new InputStreamReader(System.in));
        // File file = new File(args[0]);
        // file.createNewFile();
        // String s = r.readLine();
        // Files.writeString(Paths.get(file.toString()), s, StandardOpenOption.APPEND);
        // }
        try (InputStream in = System.in; FileOutputStream out = new FileOutputStream(args[0])) {
            int b;
            while ((b = in.read()) != -1) {
                out.write(b);
            }
        }
    }
}