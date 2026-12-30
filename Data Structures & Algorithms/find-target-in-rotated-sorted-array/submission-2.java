class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;

        // Step 1: pivot (min ka index)
        int low = 0, high = n - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > nums[high]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        int pivot = low;

        // Step 2: target kis part mein hai
        if (target >= nums[pivot] && target <= nums[n - 1]) {
            return binarySearch(nums, target, pivot, n - 1);
        } else {
            return binarySearch(nums, target, 0, pivot - 1);
        }
    }

    private int binarySearch(int[] nums, int target, int low, int high) {
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) return mid;
            else if (nums[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
}