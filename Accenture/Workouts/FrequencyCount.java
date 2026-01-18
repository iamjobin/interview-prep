import java.util.HashMap;
import java.util.Map;

class FrequencyCount {
    public static void main(String[] args) {
        printFrequencies("aabbcaa");

    }

    static void printFrequencies(String str) {

        if (str == null || str.isEmpty()) {
            System.out.println("Empty or Null String.");
            return;
        }

        Map<Character, Integer> map = new HashMap<>();
        char[] chars = str.toCharArray();
        
        for (char c : chars) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        System.out.println(map); //or
        map.forEach((ch, count) -> System.out.println(ch + ": " + count));

    }
}