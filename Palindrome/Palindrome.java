public class Palindrome {
    public static boolean isPalindrome(String s) {
        if (s == null) {
            return 
        }
        String rev = "";
        char[] arr = s.toCharArray();
        for (int i = arr.length-1; i >= 0; i--) {
            rev += arr[i];
        }
        return  rev.equalsIgnoreCase(s);
    }
}