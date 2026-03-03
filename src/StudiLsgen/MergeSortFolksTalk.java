package StudiLsgen;
        import java.util.Arrays;
public class MergeSortFolksTalk {
    static void sort(int[] inputArray, int begin, int end) {
        if (inputArray.length < 2) return;
        int mid = inputArray.length / 2;
        int midInOriginalArray = (end+begin)/2 +1;
        int[] left_half = new int[mid];
        int[] right_half = new int[inputArray.length - mid];
        // copying the elements of array into left_half
        for (int i = 0; i < mid; i++) {
            left_half[i] = inputArray[i];
        }
        // copying the elements of array into right_half
        for (int i = mid; i < inputArray.length; i++) {
            right_half[i - mid] = inputArray[i];
        }

        sort(left_half,begin, midInOriginalArray-1);
        sort(right_half, midInOriginalArray, end);

        System.out.println("Aufruf von sortiereMitMergeSort mit begin= " + begin + " und End=" + end);

        System.out.println(Arrays.toString(Arrays.copyOf(inputArray,inputArray.length)));
//        System.out.println("Zu sortierender  Array" + Arrays.toString(Arrays.copyOfRange(inputArray, begin, end +1 )));

        merge(inputArray, left_half, right_half);
//        System.out.println("Gemergender Array" + Arrays.toString(Arrays.copyOfRange(inputArray,  begin, end +1 )));
        System.out.println(Arrays.toString(Arrays.copyOf(inputArray,inputArray.length)));
    }
    static void merge(int[] arr, int[] left_half, int[] right_half) {
        int i = 0, j = 0, k = 0;
        while (i < left_half.length && j < right_half.length) {
            if (left_half[i] < right_half[j]) {
                arr[k++] = left_half[i++];
            }
            else {
                arr[k++] = right_half[j++];
            }
        }
        while (i < left_half.length) {
            arr[k++] = left_half[i++];
        }
        while (j < right_half.length) {
            arr[k++] = right_half[j++];
        }
    }
    public static void main(String[] args) {
        int[] arr = {5, 1, 7, 3, 8, 0, 1, 5, 7, 2, 8, 9, -7, 4, -9, -3, 4};
        sort(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));

    }
}