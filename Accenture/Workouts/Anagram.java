import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Anagram {
    
    public static void main(String[] args) {
        System.out.println(isAnagramFA("listen", "silent"));
    }

    static boolean isAnagram(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        char[] chars1 = str1.toCharArray();
        char[] chars2 = str2.toCharArray();
        Arrays.sort(chars1);
        Arrays.sort(chars2);
        return String.valueOf(chars1).equals(String.valueOf(chars2));

    }

    static boolean isAnagramHM(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : str1.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (char ch : str2.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) - 1);
        }
        for (int val: map.values()) {
            if (val != 0) {
                return false;
            }
        }
        return true;

    }

    static boolean isAnagramFA(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        int[] fa = new int[26];
        char[] chars1 = str1.toCharArray();
        char[] chars2 = str2.toCharArray();
        for(int i = 0; i<str1.length(); i++) {
            int index1 = chars1[i]-'a';
            int index2 = chars2[i]-'a';
            fa[index1] = fa[index1]+1;
            fa[index2] = fa[index2]-1;
        }

        for (int i : fa) {
            if (i!=0) {
                return false;
            }
        }
        return true;
    }

}
