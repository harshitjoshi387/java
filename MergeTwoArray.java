
import java.util.Arrays;

public class MergeTwoArray {

    static int[] merge(int[] arr1, int[] arr2) {

        int i = 0, j = 0, k = 0;

        int[] temp = new int[arr1.length + arr2.length];

        // Compare both arrays
        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
                temp[k] = arr1[i];
                i++;
                k++;
            }
            else {
                temp[k] = arr2[j];
                j++;
                k++;
            }
        }

        
        while (i < arr1.length) {
            temp[k] = arr1[i];
            i++;
            k++;
        }

       
        while (j < arr2.length) {
            temp[k] = arr2[j];
            j++;
            k++;
        }

        return temp;
    }

    public static void main(String[] args) {

        int[] arr1 = {1, 3, 5, 7, 9};
        int[] arr2 = {2, 4, 6, 8, 10};

        int[] result = merge(arr1, arr2);

        System.out.println(Arrays.toString(result));
    }
}
