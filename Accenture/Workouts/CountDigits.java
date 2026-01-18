import java.util.HashMap;
import java.util.Map;

public class CountDigits {
    
    public static void main(String[] args) {
        countOddEven(12345);
    }

    static void countOddEven(int n) {
        Map<String, Integer> result = new HashMap<>();
        while (n>0) {
            int lastDigit = n % 10;
            if (lastDigit % 2 == 0)  {
                result.put("Even", result.getOrDefault("Even", 0)+1);
            } else {
                result.put("Odd", result.getOrDefault("Odd", 0)+1);
            }
            n /=10;
        }
        System.out.println(result);
    }



}
