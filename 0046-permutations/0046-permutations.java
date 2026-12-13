class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> cur=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        boolean[] flag=new boolean[nums.length];
        helper(nums,0,cur,ans,flag);
        return ans;
    }
    public void helper(int[] nums,int n,List<Integer> cur,List<List<Integer>> ans,boolean[] flag){
        if(n==nums.length){
            ans.add(new ArrayList<>(cur));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(flag[i])continue;
            flag[i]=true;
            cur.add(nums[i]);
            helper(nums,n+1,cur,ans,flag);
            cur.remove(cur.size()-1);
            flag[i]=false;
        }
    }
}