class Solution {
    public int[] productExceptSelf(int[] nums) {
        int L = nums.length;
        int prefix[] = new int[L];
        int suffix[] = new int[L];
        Arrays.fill(prefix,1);
        Arrays.fill(suffix,1);

        for(int i=1;i<L;i++){
            prefix[i]=prefix[i-1]*nums[i-1];

        }
        for(int i=L-2;i>=0;i--){
            suffix[i]=suffix[i+1]*nums[i+1];
        }
        int[] ans = new int[L];
        ans[0]=suffix[0];
        ans[L-1]=prefix[L-1];
        for(int i=1;i<L-1;i++){
            ans[i]=prefix[i]*suffix[i];
        }
        return ans;
        
    }
}  
