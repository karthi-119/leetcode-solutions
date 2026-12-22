class Solution {
    public int removeElement(int[] nums, int val) {
        int s=0;
        int f=0;
        while(s<nums.length && f<nums.length){
            if(nums[f]!=val){
                int temp=nums[s];
                nums[s]=nums[f];
                nums[f]=temp;
                s++;
                f++;
            }
            else{
                f++;
            }
        }
        return s;
    }
}