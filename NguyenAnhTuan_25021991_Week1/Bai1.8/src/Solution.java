public class Solution {
    public static boolean isPalindrome(int n) {
        int rev = 0, tmp = n;
        while (n != 0) {
            int d = n % 10;
            n /= 10;
            if (d > 0 && (Integer.MAX_VALUE - d) / 10 < rev)
                return false;
            if (d < 0 && (Integer.MIN_VALUE - d) / 10 > rev)
                return false;
            rev = rev * 10 + d;
        }
        return rev == tmp;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.isPalindrome(441144));
    }
}
