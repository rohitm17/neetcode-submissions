class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int L = nums.length;
        Arrays.sort(nums);

        for(int i = 0; i < L - 2; i++) {
            if(i > 0 && nums[i] == nums[i - 1]) continue; // skip duplicate i

            int j = i + 1, k = L - 1;
            while(j < k) {
                int sum = nums[i] + nums[j] + nums[k];

                if(sum < 0) {
                    j++;
                } else if(sum > 0) {
                    k--;
                } else {
                    ans.add(Arrays.asList(nums[i], nums[j], nums[k]));

                    // Skip duplicate j
                    while(j < k && nums[j] == nums[j + 1]) j++;
                    // Skip duplicate k
                    while(j < k && nums[k] == nums[k - 1]) k--;

                    j++;
                    k--;
                }
            }
        }

        return ans;
    }
}