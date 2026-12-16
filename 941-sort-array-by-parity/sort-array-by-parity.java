class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int s=0;
        int f=0;
        while(s<nums.length && f<nums.length){
            if(nums[f]%2==0)
            {
               int temp = nums[s];
               nums[s]=nums[f];
               nums[f]=temp;
               s++;
               f++;
            }
            else{
                f++;
            }
        }
        return nums;
    }
}