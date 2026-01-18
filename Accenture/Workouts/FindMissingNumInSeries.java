import java.util.Arrays;

class FindMissingNumInSeries {

    public static void main(String[] args) {
        System.out.println(find(new int[]{1,2,3,5}));
    }
    static int find(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 1;
        }
        int n = nums.length;
        int actualN = n + 1;
        int sumOfN = actualN * (actualN+1)/2;
        int sum = Arrays.stream(nums).sum();
        return sumOfN - sum; 
    }

}