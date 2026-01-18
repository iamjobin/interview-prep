import java.util.HashMap;
import java.util.Map;

public class SumOfUniq {
    
    public static void main(String[] args) {
        sumOfUniq(new int[]{2,2,3,4,5});
    }

    static void sumOfUniq(int[] nums) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0)+1);
        }

        int sum = 0;
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() == 1) {
                sum += entry.getKey();
            }
        }
        System.out.println(sum);
    }

}
