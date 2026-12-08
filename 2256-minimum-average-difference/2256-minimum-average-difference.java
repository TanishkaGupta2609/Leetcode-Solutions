class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        long[] pre=new long[n+1];
        pre[0]=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            pre[i+1]=sum;
        }
        int ans=0;
        long minDiff=Long.MAX_VALUE;
        for(int i=1;i<=n;i++){
            long temp=sum-pre[i];
            int len=n-i;
            long cur=pre[i]/i;
            long min=min=(len==0)?0:temp/len;
            long var=Math.abs(cur-min);
            if(var<minDiff){
                minDiff=var;
                ans=i-1;
            }
            
        }
        return ans;
    }
}