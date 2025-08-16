package Arrays;

public class RotateArraybyD {
    public static void reverse(int arr[],int start,int end) {
        while(start<=end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public static void RotateArrayD(int arr[],int d) { //O(2N) SC -> O(1)
        int n = arr.length;
        reverse(arr,0,n-d-1);
        reverse(arr,n-d,n-1);
        reverse(arr,0,n-1);
    }

    public static void RotateArray(int arr[], int d) { // O(N) time, O(1) space
        int n = arr.length;
        d = d % n; // Handle cases where d > n
        reverse(arr, 0, d - 1);
        reverse(arr, d, n - 1);
        reverse(arr, 0, n - 1);
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7};
        RotateArrayD(arr, 3);
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i]+" ");
        }
        // int n = arr.length;
        // //BruteForce -> O(N) + O(N-D) + O(D) = O(N-D)
        // int d = 3;
        // int temp[] = new int[d];
        // for(int i=0;i<d;i++) {
        //     temp[i] = arr[i];
        // }
        // for(int i=d;i<n;i++) {
        //     arr[i-d] = arr[i];
        // }
        // //int j=0;
        // for(int i=0;i<d;i++) { -> alternative loop -> //for(int i=n-d;i<n;i++)
        //                                                  //arr[i] = temp[i-(n-d)];
        //     arr[i+d+1] = temp[i];
        //     //j++;
        // }
        // for(int i=0;i<n;i++) { 
        //     System.out.println(arr[i]);
        // }
    }
}
