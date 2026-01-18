public class Fibo {
    
    public static void main(String[] args) {
        printFibo(10);
    }

    static void printFibo(int n) {
        int first = 0;
        int second = 1;
        for (int i = 1; i <= n; i++) {
            System.out.print(first + ", ");
            int next = first + second;
            first = second;
            second = next;
        }
    }

}
