import java.util.Arrays;

public class SortArgs {
    public static void sort(String[] args) {
        Arrays.sort(args);
        String s = "";
        for (int i = 0; i < args.length; i++) {
            s += args[i];
            if (i < args.length-1) {
                s += " ";
            }
        }
        System.out.println(s);
        // Arrays.sort(args);
    }
}