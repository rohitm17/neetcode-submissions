class Solution {
    public int maxProfit(int[] prices) {
        int L = prices.length;
        int[] prefixmin = new int[L];
        int[] suffixmax = new int[L];
        prefixmin[0]=prices[0];
        suffixmax[L-1]=prices[L-1];
        for(int i=1;i<L;i++){
            prefixmin[i]=Math.min(prices[i],prefixmin[i-1]);
        }
        for(int i=L-2;i>=0;i--){
            suffixmax[i]=Math.max(prices[i],suffixmax[i+1]);
        }


        int max=0;
        for(int i=0;i<L;i++){
            max = Math.max(max, suffixmax[i]-prefixmin[i]);
        }
        return max;
    }
}
