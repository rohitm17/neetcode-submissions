class Solution {
    public int[] twoSum(int[] nums, int target) {
        int L = nums.length;
        int[] res = new int[2];
        Map<Integer,Integer> m = new HashMap<>();
        m.put(nums[0],0);
        for(int i=1;i<L;i++){
            if(m.containsKey(target-nums[i])){
                res[0]=m.get(target-nums[i]);
                res[1] =i;
                break;
            }else{
                m.put(nums[i],i);
            }
        }
        return res;
    }
}
