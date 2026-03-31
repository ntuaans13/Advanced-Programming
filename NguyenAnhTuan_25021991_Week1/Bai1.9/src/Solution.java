public class Solution {
    public static int sumOfDigits(int n) {
        if (n < 0)
            n = -n;
        int sum = 0;
        while (n != 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.sumOfDigits(5678));
    }
}
