class Solution {
    public int longestConsecutive(int[] nums) {
        int result = 0;

        HashSet<Integer> hs = new HashSet<>();

        for(int num:nums){
            hs.add(num);
        }

        for(int i=0;i<nums.length;i++){
            int count = 1;
            if(!hs.contains(nums[i]-1)){
                int j = 1;
                while(hs.contains(nums[i]+j)){
                    count++;
                    j++;
                }
            }
            result = Math.max(result,count);
        }
        return result;
    }
}
