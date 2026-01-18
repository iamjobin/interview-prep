import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class RemoveDups {

    public static void main(String[] args) {
        removeDupImp(new int[]{5, 4, 3, 5, 4, 3, 1, 2, 0});       
    }

    static void removeDup(int[] nums) {
        Set<Integer> list = new HashSet<>();
        for (int num : nums) {
            list.add(num);
        }
        list = list.stream().sorted().collect(Collectors.toSet());
        System.out.println(list);
    }

    static void removeDupImp(int[] nums) {
        Set<Integer> sorted = Arrays.stream(nums).boxed().collect(Collectors.toCollection(TreeSet::new));
        System.out.println(sorted);
    }

}
