class Solution {
    public int maxProduct(int[] nums) {
        int ans=Integer.MIN_VALUE;
        int prod=0;
        for(int i=0;i<nums.length;i++){
            prod=prod*nums[i];
            ans=Math.max(prod,ans);
            if(prod<0){
                prod=0;
            }
        }
        return ans;
    }
}