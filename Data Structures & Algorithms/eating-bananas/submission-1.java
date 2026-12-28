class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int L = piles.length,res=0;
        Arrays.sort(piles);
        int low =1,max = piles[L-1];
        
        while(low>0 && max<=piles[L-1] && low<=max){
            int mid = low + (max - low) / 2;   // safe midpoint
            long sum = 0;                      // int ki jagah long
            for(int i=0;i<L;i++){
                int d = piles[i]/mid;
                if(piles[i]%mid !=0){
                    d++;
                }
                sum+=d;
            }
            if(sum<=h){
                res = mid;
                max = mid-1;
            }else{
                low = mid+1;
            }


        }
        return res;
    }
}
