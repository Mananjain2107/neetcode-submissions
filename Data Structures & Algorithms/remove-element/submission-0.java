class Solution {
    public int removeElement(int[] nums, int val) {
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                int a=nums[i];
                nums[i]=nums[j];
                nums[j]=a;
                j++;
            }
        }
        int count =0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val) count++;
        }
        return count;
    }
}