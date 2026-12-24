class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int L = nums.length;
        int[] res = new int[L-k+1];
        int max=Integer.MIN_VALUE;
        for(int i=0;i<k;i++){
            max = Math.max(max,nums[i]);
        }
        res[0]=max;
        for(int i=1;i<=L-k;i++){
            if(nums[i-1]==max){
                if(nums[i+k-1]<max){
                    max=findmax(nums,i,k);
                }
               
            }
             max=Math.max(max,nums[i+k-1]);
            res[i]=max;
        }
        return res;
        
    }
    public int findmax(int[] nums,int i, int k){
        int m=Integer.MIN_VALUE;
        for(int j=i;j<i+k;j++){
            m = Math.max(m,nums[j]);
        }
        return m;
    }
}
