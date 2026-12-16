class Solution {
    public void moveZeroes(int[] nums) {
         int s=0;
         int f=0;
         while(s<nums.length && f<nums.length)
         if(nums[f]!=0){
            int temp=nums[f];
            nums[f]=nums[s];
            nums[s]=temp;
            s++;
            f++;
         }
         else{
            f++;
         }
         return;
    }
}