import java.util.ArrayList;

public class CleanExtract {
    public static String extract(String s) {
        if (s.length() == 0) {
            return  "";
        }
        int n=0;
        String[] arr = s.split("\\|");
        ArrayList<String> res = new ArrayList<>();
        for (String elem : arr) {
            n = 0;
            String sub = "";
            String sub2 = "";
            char[] word = elem.toCharArray();
            for (int i = 0; i < word.length; i++) {
                if (word[i] == '.') {
                    n++;
                    continue;
                }
                if (n == 1) {
                    sub += word[i];
                }
                sub2 += word[i];
                if (i == word.length-1 && n == 0) {
                    sub = sub2.trim();
                }
            }
            res.add(sub.trim());
        }
        boolean is = false;
        if (n != 0) {
            is = true;
        }
        // return res.toString();
        String result = "";
        Object[] f = res.toArray();
        for (int i = 0; i < f.length; i++) {
            result += f[i];
            if (i < f.length-1) {
                result += " ";
            } else {
                if (is) {
                result += ".";
                }
            }
        }
        result = result.replace("  ", " ");
        return  result.trim();
    }
}