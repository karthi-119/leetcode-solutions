class Solution {
    public int removeDuplicates(int[] nums) {
        int s=0;
        int f=1;
        while(s< nums.length && f<nums.length) {
            if(nums[s]!=nums[f]){
                s++;
                int temp=nums[s];
                nums[s]=nums[f];
                nums[f]=temp;
                f++;
            }
            else{
                f++;
            }
        }
        return s+1;
    }
}