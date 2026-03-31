public class Solution {
    public static long fibonacci(long n) {
        if (n < 0)
            return -1;
        if (n <= 1)
            return n;

        long fn_1 = 0, fn = 1;
        for (int i = 2; i <= n; ++i) {
            long nxt;
            if (Long.MAX_VALUE - fn >= fn_1)
                nxt = fn + fn_1;
            else
                nxt = Long.MAX_VALUE;
            fn_1 = fn;
            fn = nxt;
        }
        return fn;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.fibonacci(10));
    }
}
