import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Capitalize {
    public static void capitalize(String[] args) throws IOException {
        if (args.length < 2) {
            return;
        }
        String input = new String(Files.readAllBytes(Paths.get(args[0])));
        String capitalized = "";
        String[] words = input.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
            capitalized += capitalizeFirstLetter(words[i].trim().toLowerCase());
            if (i < words.length-1) {
                capitalized += " ";
            }
        }
        }

        FileOutputStream out = new FileOutputStream(args[1]);
        byte[] bytes = capitalized.getBytes();
        out.write(bytes);
    }

    public static String capitalizeFirstLetter(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }
}