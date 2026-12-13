class Solution {
    public int longestConsecutive(int[] nums) {

      
       int L = nums.length;
       if(L==0){
        return 0;
       }
       int c=1,maxc=1;
        Arrays.sort(nums);
       for(int i=1;i<L;i++){
        if(nums[i]==nums[i-1]){
            continue;
        }
        if(nums[i]-nums[i-1]==1){
            c++;
            maxc= maxc<c? c:maxc;
        }else {
            c=1;
        }
       }
       return maxc;
        
    }
}


