class Solution {
    public static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        reverse(nums, 0, n - 1); // 1. Reverse the entire array
        reverse(nums, 0, k - 1); // 2. Reverse the first k elements
        reverse(nums, k, n - 1); // 3. Reverse the remaining elements
    }
}