class Solution {
    public static int binarySearch(int[] arr, int target , int left , int right) {

        while (left <= right) {
            // Prevents integer overflow for large arrays
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid; // Target found
            }
            if (arr[mid] < target) {
                left = mid + 1; // Search right half
            } else {
                right = mid - 1; // Search left half
            }
        }
        return -1; // Target not found
    }
    public int[] twoSum(int[] nums, int target) {

        int n = nums.length-1;

        int l = 0,r = n;

        int a[] = new int[2];
        
        while(l<n){
            int ans = binarySearch(nums,target-nums[l],l+1,r);
            if(ans != -1){
                a[0] = l+1;
                a[1] = ans+1;
                break;
            }else{
                l++;
            }
        }
    return a;
    }
}
