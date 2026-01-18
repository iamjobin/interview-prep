import java.util.HashSet;
import java.util.Set;

public class InterSection {
    
    public static void main(String[] args) {
        interSection(new int[]{4, 1, 5, 6, 7, 8, 9},
        new int[]{1, 2, 4, 5, 3, 5, 4});
    }

    static void interSection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums1) {
            set.add(num);
        }
        Set<Integer> commonElements = new HashSet<>();
        for (int num : nums2) {
            if (set.contains(num)) {
                commonElements.add(num);
            }
        }
        System.out.println(commonElements);
    }

}
