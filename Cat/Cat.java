import java.io.*;

public class Cat {
    public static void cat(String[] args) throws IOException {
        if (args.length != 1) {
                return;
        }
        BufferedReader reader;
       try {
   reader = new BufferedReader(new FileReader(args[0]));
   String line = reader.readLine();

   while (line != null) {
    System.out.println(line);
    // read next line
    line = reader.readLine();
   }

   reader.close();
  } catch (IOException e) {
   e.printStackTrace();
  }
    }
}