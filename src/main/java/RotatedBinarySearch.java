public class RotatedBinarySearch {

    public static int search(int[] nums, int target) {

        // null or empty
        if (nums ==null || nums.length == 0)
            return -1;

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            // Target found
            if (nums[mid] == target)
                return mid;

            // Check if left half sorted
            if (nums[left] <= nums[mid]) {

                // Target in left half
                if (target >= nums[left] && target < nums[mid]) {

                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {

                // Right half sorted
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

        }

        return -1;
    }
    public static void main(String[] args) {
        int[] nums = {4,5,6,7,0,1,2};
        int target = 0;

        int index = search(nums, target);

        System.out.println("Target found at index: " + index);
    }
}
