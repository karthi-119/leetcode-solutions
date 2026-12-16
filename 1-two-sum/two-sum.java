class Solution {
    public int[] twoSum(int[] nums, int target) {
        int res1=0;
        int res2=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    res1=i;
                    res2=j;
                    break;
                }
            }
        }
        return new int[]{res1,res2};
    }

}
