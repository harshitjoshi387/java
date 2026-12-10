
import java.util.Arrays;

public class MergeSort1 {

    public static void main(String[] args) {

        int[] arr = {12, 31, 35, 8, 17, 32};

        int start = 0;
        int end = arr.length - 1;

        mergeSort(arr, start, end);

        System.out.println(Arrays.toString(arr));
    }

    public static void mergeSort(int[] arr, int start, int end) {

        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;

        // Divide left half
        mergeSort(arr, start, mid);

        // Divide right half
        mergeSort(arr, mid + 1, end);

        // Merge both sorted halves
        merge(arr, start, mid, end);
    }

    public static void merge(int[] arr, int start, int mid, int end) {

        int[] temp = new int[end - start + 1];

        int i = start;
        int j = mid + 1;
        int k = 0;

        
        while (i <= mid && j <= end) {

            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }

            k++;
        }

        
        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        
        while (j <= end) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        
        for (int x = 0; x < temp.length; x++) {
            arr[start + x] = temp[x];
        }
    }
}
