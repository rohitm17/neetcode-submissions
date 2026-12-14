class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        int L = nums.length;
       Arrays.sort(nums);
        for(int i=0;i<L;i++){
             if (i > 0 && nums[i] == nums[i - 1]) continue; // skip dup i

            int val = 0-nums[i];
             Set<Integer> s = new HashSet<>();
            for(int j=i+1;j<L;j++){
               

               if(s.contains(val-nums[j])){
               res.add(Arrays.asList(nums[i], nums[j], val - nums[j])); 
                while (j + 1 < L && nums[j] == nums[j + 1]) j++; // skip AFTER finding  
               }
                s.add(nums[j]);

            }
        }
        return res;
    }
}
