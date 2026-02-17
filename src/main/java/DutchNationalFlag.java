public class DutchNationalFlag {


    // sorting function
    public static void sortColors(int[] arr) {

        // Edge case 1: Null or Empty array
        if(arr == null || arr.length == 0) {
            System.out.println("Array is empty or null");
            return;
        }

        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {
            if (arr[mid]== 0){
                int temp = arr[mid];
                arr[mid] = arr[low];
                arr[low] = temp;
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else if (arr[mid] == 2) {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            } else {
                throw new IllegalArgumentException("Array contais elements other than 0,1,2");
            }
        }

    }

    // Utility function to print array
    public static void printArray(int[] arr) {

        for(int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // main method
    public static void main(String[] args) {
        int[] arr = {2,0,2,1,1,0};
        System.out.print("Before Sorting: ");
        printArray(arr);

        sortColors(arr);

        System.out.print("After Sorting: ");
        printArray(arr);
    }

}
