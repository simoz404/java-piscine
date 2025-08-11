public class CleanExtract {
    public static String extract(String s) {
        char[] chars = s.trim().toCharArray();
        String str = "";
        boolean is = true;
        for (int i = 0; i < chars.length; i++) {
            if (Character.isAlphabetic(chars[i]) || chars[i] == ' ' || chars[i] == ',' || (i == chars.length-1 && chars[i] == '.')) {
                if (chars[i] != ' ') {
                    is = true;
                }
                if (is) {
                    str += chars[i];
                    if (chars[i] == ' ') {
                        is = false;
                    }
                }
            }
        }
        return  str.trim();
    }
}