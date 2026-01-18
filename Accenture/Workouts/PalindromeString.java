public class PalindromeString {
    
    public static void main(String[] args) {
        System.out.println(isPalindrome("malayalam"));
    }

    static boolean isPalindrome(String str1) {
        int left = 0;
        int right = str1.length()-1;
        //Case and non-alphanumeric handling (if needed):
        str1 = str1.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        while (left < right) {
            if (str1.charAt(left) != str1.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

}
