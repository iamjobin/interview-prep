public class RemoveVowels {
    
    public static void main(String[] args) {
        System.out.println(remove("Accenture"));
    }

    static String remove(String str) {
        return str.replaceAll("(?i)[aeiou]", "");
    }

}
