public class StringReplace {
    public static String replace(String s, char target, char replacement) {
        String str = s.replace(target, replacement);
        return str;
    }
    public static String replace(String s, String target, String replacement) {
        String str = s.replaceAll(target, replacement);
        return str;
    }
}