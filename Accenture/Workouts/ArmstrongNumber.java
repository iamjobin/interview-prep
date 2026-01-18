public class ArmstrongNumber {
    
    public static void main(String[] args) {
        System.out.println(isArm(153));
    }

    static boolean isArm(int n) {
        int sum = 0;
        int actualN = n;
        int digits = String.valueOf(actualN).length();
        while (n>0) {
            sum += Math.pow(n%10, digits);
            n /= 10;
        }
        return actualN ==sum; 
    }

}
