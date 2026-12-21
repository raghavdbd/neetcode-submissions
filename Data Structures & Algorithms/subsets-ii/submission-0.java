class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>>ans= new ArrayList<>();

        solve(nums, ans, 0, new ArrayList<>());
        return ans;
        
    }


    public void solve(int nums[],  List<List<Integer>>ans, int ind,List<Integer>l1 ){

        if(ind==nums.length){
            ans.add(new ArrayList<>(l1));
            return;
        }
        l1.add(nums[ind]);
        solve(nums, ans, ind+1, l1);
        l1.remove(l1.size()-1);
        while(ind+1<nums.length && nums[ind+1]==nums[ind]){
            ind++;
        }

         solve(nums, ans, ind+1, l1);

    }
}
