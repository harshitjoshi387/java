import java.util.Arrays;

public class insertionSort {
    public static void main(String[] args) {
        int[] arr = { 1, 3, 2, 9, 6, 7 };
        Selection(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static int[] Selection(int[] arr) {
        int temp;
        for (int i = 0; i < arr.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
        return arr;
    }
}
