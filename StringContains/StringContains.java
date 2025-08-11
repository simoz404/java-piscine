public class StringContains {
    public static boolean isStringContainedIn(String subString, String s) {
        if (s != null) {
            if (subString == null) {
                return false;
            }
            return s.contains(subString);
        }
        return false;
    }
}