public class StringConcat {
    public static String concat(String s1, String s2) {
        String s = "";
        if (s1 != null && s1.length() == 0) {
            s += s1;
        }
        if (s2 != null && s2.length() == 0) {
            s += s2;
        }
        return  s;
    }
}