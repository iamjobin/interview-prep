public class ReverseWords {
    
    public static void main(String[] args) {
        System.out.println(revWord("Java Spring Boot Developer"));
    }

    static String revWord(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        String[] strings = str.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = strings.length-1; i >= 0; i--) {
            sb.append(strings[i]);
            if (i != 0) {
                sb.append(" ");            
            }
        }
        return sb.toString();
    }

}
