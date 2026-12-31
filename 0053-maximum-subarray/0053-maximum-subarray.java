class Solution {
    public int maxSubArray(int[] nums) {
        // int ans=Integer.MIN_VALUE;

        // for(int i=0;i<nums.length;i++){
        //     int sum=0;                               //TLE
        //     for(int j=i;j<nums.length;j++){
        //         sum=sum+nums[j];
        //         ans=Math.max(ans,sum);
        //     }
        // }
        // return ans;

        int ans=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
            ans=Math.max(ans,sum);
            if(sum<0){
                sum=0;

            }
        }
        return ans;
    }
}