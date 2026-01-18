import java.util.Arrays;

public class MoveZeros {
    
    public static void main(String[] args) {
        System.err.println(Arrays.toString(move(new int[]{0,0,1})));
    }

    static int[] move(int[] nums) {
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] != 0) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
            }
        }
        return nums;
    }

}
