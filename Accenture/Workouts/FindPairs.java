import java.util.HashSet;
import java.util.Set;

public class FindPairs {
    
    public static void main(String[] args) {
        findPairs(new int[]{2,4,3,5,7,8,9}, 7);
    }

    static void findPairs(int[] nums, int n) {
        Set<Integer> set = new HashSet<>();
        Set<String> printed = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            int pair = n - num;
            if (set.contains(pair)) {
                int a = Math.min(num, pair);
                int b = Math.max(num, pair);
                String key = a + "," + b;
                if (!printed.contains(key)) {
                    System.out.println("(" + key + ") ");
                    printed.add(key);  
                }
            }
        }

    }

}
