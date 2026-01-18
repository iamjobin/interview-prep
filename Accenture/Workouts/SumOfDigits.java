public class SumOfDigits {
    
    public static void main(String[] args) {
        System.out.println(sumOfN(567));
    }

    static int sumOfN(int n) {
        int sum = 0;
        while (n>0) {
            sum += n%10;
            n /= 10;
        }
        return sum;
    }

}
