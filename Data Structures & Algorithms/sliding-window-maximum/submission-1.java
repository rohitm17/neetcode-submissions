class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;

        Deque<Integer> dq = new ArrayDeque<>();  
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<n;i++){

            //step1 : make space for nums[i], remove older indices
            while(!dq.isEmpty() && dq.peekFirst()<=i-k){
                dq.pollFirst();
            }
            //step 2 : add next max element for next window
            while(!dq.isEmpty()  && nums[dq.peekLast()]<nums[i]){
                dq.pollLast();
            }
            //step 3 : add element index
            dq.addLast(i);

            //step 2 : add in res
            if(i>=k-1){
                res.add(nums[dq.peekFirst()]);
            }

        }

        return res.stream().mapToInt(Integer::intValue).toArray();
        
    }    
       
}
