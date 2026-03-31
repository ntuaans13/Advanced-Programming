public class Solution {
    public static int GCD(int a, int b) {
        if(b == 0) return a;
        return GCD(b, a % b);
    }

    public static void main(String[] args){
        Solution solution = new Solution();
        System.out.println(solution.GCD(18, 36));
    }
}
