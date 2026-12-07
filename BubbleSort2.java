import java.util.Arrays;
public class BubbleSort2 {

    public static void main(String[] args) {
        int arr[] = {3, 5, 8, 2};

        sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static int[] sort(int[] arr) {
        int temp;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]>arr[j+1]){
                   temp =arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    
                }
            }
        }

        return arr;
    }
}