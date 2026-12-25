class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int ans = -1,rows = matrix.length,cols=matrix[0].length;
        for(int i=0;i<rows;i++){
            if(matrix[i][0]<= target && matrix[i][cols-1]>=target){
                ans = search(matrix[i],target);
            }
        }
        return ans==-1?false:true;
    }
     public int search(int[] nums, int target) {
        int L = nums.length;
       
        int l=0,r=L-1;
        while(l<=r){
            int mid = (l+r)/2;
            if(nums[mid]==target){
                return mid;
            }else if(nums[mid]<target){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        return -1;
    }
}
