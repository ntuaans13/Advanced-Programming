public class Solution {
    public static int secondLargest(int[] a) {
        int max1 = a[0], max2 = a[0];
        for(int x : a) {
            if(x == max1) continue;
            if(x > max2) {
                max2 = x;
            }
            if(max1 < max2) {
                int tmp = max1;
                max1 = max2;
                max2 = tmp;
            }
        }
        if(max1 == max2) return -1;
        return max2;
    }
    public static void main(String[] args){
        Solution solution = new Solution();
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(solution.secondLargest(arr));
    }
}
