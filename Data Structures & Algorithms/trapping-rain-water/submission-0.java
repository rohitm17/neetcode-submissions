class Solution {
    public int trap(int[] height) {
        int L = height.length;
        int[] leftmax = new int[L];
        leftmax[0]=height[0];
        for(int i=1;i<L;i++){
            leftmax[i]=Math.max(leftmax[i-1],height[i]);
        }
        int[] rightmax = new int[L];
        rightmax[L-1] = height[L-1];
        for(int i=L-2;i>=0;i--){
            rightmax[i]=Math.max(rightmax[i+1],height[i]);
        }

        int sum=0,val;
        for(int i=0;i<L;i++){
            val = Math.min(leftmax[i],rightmax[i])-height[i];
            sum += val;
        }
        return sum;
        
    }
}
