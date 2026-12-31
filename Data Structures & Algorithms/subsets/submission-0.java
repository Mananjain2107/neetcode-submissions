class Solution {
    public void generate(int index,int[] nums,List<List<Integer>> result,List<Integer> ls){
        if(index==nums.length){
            if(!result.contains(ls)){
                result.add(new ArrayList<>(ls));
                return;
            }
        }
            ls.add(nums[index]);
            generate(index+1,nums,result,ls); // pick
            ls.remove(ls.size()-1);
            generate(index+1,nums,result,ls); // not pick
        }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> ls = new ArrayList<>();

        generate(0,nums,result,ls);
        return result;
    }
}
