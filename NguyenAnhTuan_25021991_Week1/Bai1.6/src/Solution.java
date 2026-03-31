public class Solution {
    static boolean isPrime(int n) {
        for (int i = 2; i * i <= n; ++i)
            if (n % i == 0)
                return false;
        return n > 2;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.isPrime(36));
    }
}
