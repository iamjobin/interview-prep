import java.util.Arrays;

public class NthLargest {
    
    public static void main(String[] args) {
        System.out.println(nThLargest(new int[]{7,8,4,3,23,45,01}, 4));
    }

    static int nThLargest(int[] nums, int n) {
        if (n > nums.length || n < 1) {
            System.out.println("Invalid n");
            return -1;
        }
        Arrays.sort(nums);
        return nums[nums.length - n];
    }

    static int nThSmallest(int[] nums, int n) {
        if (n > nums.length || n < 1) {
            System.out.println("Invalid n");
            return -1;
        }
        Arrays.sort(nums);
        return nums[n-1];
    }

}
