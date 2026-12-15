public class RangeSum {

    public static int findSum(int[] arr,int right,int left){
        int [] prefixSum=new int [arr[left]-arr[right]];

        for(int i=right;i<=left;i++){
            prefixsum[i]=prefixSum[i-1]+arr[i];
            

        }
        return prefixSum;

    }
    public static void main (String[] args){
        int [] arr={2,4,6,1,3};
        int left=1;
        int right=3;
        findSum(arr,right,left);
    }
}
