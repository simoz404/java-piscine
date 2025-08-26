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
        return s;
    }
}