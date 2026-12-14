class Solution {
    public int maxArea(int[] height) {
        int sum =0,L = height.length;
        int i=0,j=L-1,area =Integer.MIN_VALUE,d=0;
        while(i<j){
            d = j-i;
            area =  Math.min(height[i],height[j])*d;
            if(area>sum){
                sum = area;
            }
            if(height[i]<height[j]){
                i++;
            }
            else if(height[i]>height[j]){
                j--;
            }else{
                i++;
                j--;
            }
        }
        return sum;
    }
}