class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int pivot = -1;

        // 1. Find the first decreasing element from the right (include index 0)
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                pivot = i;
                break;
            }
        }

        // If no pivot is found, the array is in descending order; reverse the whole array
        if (pivot == -1) {
            reverse(nums, 0, n - 1);
            return;
        }

        // 2. Find the smallest number greater than nums[pivot] to its right and swap
        for (int i = n - 1; i > pivot; i--) {
            if (nums[i] > nums[pivot]) {
                swap(nums, pivot, i);
                break;
            }
        }

        // 3. Reverse the subarray to the right of the pivot
        reverse(nums, pivot + 1, n - 1);
    }

    private void reverse(int[] arr, int left, int right) {
        while (left < right) {
            swap(arr, left, right);
            left++;
            right--;
        }
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
