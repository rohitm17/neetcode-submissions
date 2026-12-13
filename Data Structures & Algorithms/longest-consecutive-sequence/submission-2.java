class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for (int i : nums) s.add(i);

        int max = 0;
        for (int val : s) {           // ← iterate the set, not nums
            if (!s.contains(val - 1)) { // start of a sequence
                int c = 1, v = val + 1;
                while (s.contains(v)) {
                    c++;
                    v++;
                }
                max = Math.max(max, c);
            }
        }
        return max;
    }
}   

//in O(n)