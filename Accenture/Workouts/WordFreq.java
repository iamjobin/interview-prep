import java.util.LinkedHashMap;
import java.util.Map;

public class WordFreq {
    
    public static void main(String[] args) {
        wordFreq("Java is fun and Java is powerful");
    }

    static void wordFreq(String sentence) {
        String[] words = sentence.split("\\s+");
        Map<String, Integer> result = new LinkedHashMap<>();
        for (String word : words) {
            word = word.trim();
            result.put(word, result.getOrDefault(word, 0) +1);
        }
        for (Map.Entry<String, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

}
