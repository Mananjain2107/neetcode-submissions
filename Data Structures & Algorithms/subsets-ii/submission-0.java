class Solution {
    public void generate(int index,int nums[],List<Integer> ans,List<List<Integer>> result){
        if(index==nums.length){
            List<Integer> sorted = new ArrayList<>(ans);
            Collections.sort(sorted);
            if (!result.contains(sorted)) {
                result.add(sorted);
            }
            return;
        }

        ans.add(nums[index]);
        generate(index+1,nums,ans,result);
        ans.remove(ans.size()-1);
        generate(index+1,nums,ans,result);
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        List<List<Integer>> result=new ArrayList<>();

        generate(0,nums,ans,result);

        return result;
    }
}