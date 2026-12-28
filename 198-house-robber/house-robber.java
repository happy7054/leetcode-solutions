class Solution {
    public int rob(int[] nums) {
        int a=0, b=0;
        for(int i=0; i<nums.length; i++){
            int t = b;
            b = Math.max(b, a + nums[i]);
            a=t;
        }
        return b;
    }
}