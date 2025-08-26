import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexReplace {
    public static String removeUnits(String s) {
        Pattern p = Pattern.compile("\\d+cm( |$)|\\d+€( |$)");
        Matcher m = p.matcher(s);
        if (m.find()) {
            return s.replaceAll("cm|€", "");
        } else {
            return s;
        }
    }
    
    public static String obfuscateEmail(String s) {
        Pattern p = Pattern.compile("(\\.|-|_)(.*?)(@)");
        Matcher m = p.matcher(s);
        if (m.find()) {
            String str = "*".repeat(m.group(2).length());
            s = s.replaceAll("(\\.|-|_)(.*?)(@)", "$1"+str+"$3");
        } else {
            Pattern p2 = Pattern.compile("(\\w{1,3})(\\w{1,})(@)");
            Matcher m2 = p2.matcher(s);
            if (m2.find()) {
            String str = "*".repeat(m2.group(2).length());
            s = s.replaceAll("(\\w{1,3})(\\w{1,})(@)", "$1"+str+"$3");
            }
        }
        Pattern p2 = Pattern.compile("(@)(\\w{1,})(.)(\\w{1,})$");
        Matcher m2 = p2.matcher(s);
        if (m2.find()) {
            if (m2.group(4).equals("com")) {
                String str = "*".repeat(m2.group(2).length());
                return s.replaceAll("(@)(\\w{1,})(.)", "$1"+str+"$3");
            } else {
                String str1 = "*".repeat(m2.group(2).length());
                String str2 = "*".repeat(m2.group(4).length());
                return s.replaceAll("(@)(\\w{1,})(.)(\\w{1,})$", "$1"+str1+"$3"+str2);
            }
        }
        Pattern p3 = Pattern.compile("(@)(\\w{1,})(.)(\\w{1,})(.)(\\w{1,})$");
        Matcher m3 = p3.matcher(s);
        if (m3.find()) {
            String str1 = "*".repeat(m3.group(2).length());
            String str2 = "*".repeat(m3.group(6).length());
            return s.replaceAll("(@)(\\w{1,})(.)(\\w{1,})(.)(\\w{1,})$", "$1"+str1+"$3"+"$4"+"$5"+str2);
        }
        return s;
    }
}