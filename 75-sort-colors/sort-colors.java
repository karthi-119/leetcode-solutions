class Solution {
    public void sortColors(int[] nums) {
        int left=0;
        int right=nums.length-1;
        int track=0;
        while(track<=right && track<nums.length)
        if(nums[track]==0){
            int temp=nums[left];
            nums[left]=nums[track];
            nums[track]=temp;
            track++;
            left++;
        }
        else if(nums[track]==2){
            int temp=nums[right];
            nums[right]=nums[track];
            nums[track]=temp;
            right--;
        }
        else if(nums[track]==1){
            track++;
        }
        return ;
    }

}