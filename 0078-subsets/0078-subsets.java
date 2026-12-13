class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> cur=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        helper(nums,0,cur,ans);
        return ans;
    }
    public void helper(int[] nums,int n,List<Integer> cur,List<List<Integer>> ans){
        if(n==nums.length){
            ans.add(new ArrayList<>(cur));
            return;
        }
        cur.add(nums[n]);
        helper(nums,n+1,cur,ans);
        cur.remove(cur.size()-1);
        helper(nums,n+1,cur,ans);
    }
}