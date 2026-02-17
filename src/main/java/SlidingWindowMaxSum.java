public class SlidingWindowMaxSum {

    public static int maxSum(int[] arr, int k) {

        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }

        if (k <= 0) {
            throw new IllegalArgumentException("k must be > 0");
        }

        if (k > arr.length) {
            throw new IllegalArgumentException("k cannot be greater than array length");
        }


        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;

        for (int i = k; i < arr.length; i++) {

            windowSum = windowSum - arr[i - k] + arr[i];
            maxSum = Math.max(maxSum,windowSum);
        }

        return maxSum;
    }


    public static void main(String[] args) {
        int[] arr = {2,1,5,1,3,2};

        int k = 3;

        System.out.println("Maximum Sum: " + maxSum(arr, k));
    }
}
