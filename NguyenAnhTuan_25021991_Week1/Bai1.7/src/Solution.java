public class Solution {
    public static int reverse(int n) {
        int rev = 0;
        while(n != 0) {
            int d = n % 10;
            n /= 10;
            if (d > 0 && (Integer.MAX_VALUE - d) / 10 < rev)
                return 0;
            if (d < 0 && (Integer.MIN_VALUE - d) / 10 > rev)
                return 0;
            rev = rev * 10 + d;
        }
        return rev;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.reverse(123123));
    }
}
