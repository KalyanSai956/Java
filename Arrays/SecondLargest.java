package Arrays;

public class SecondLargest {
    public static int SecondLargestNum(int arr[]) {
        int largest = arr[0];
        int slargest = Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++) {
            if(arr[i] > largest) {
                slargest = largest;
                largest = arr[i];
            } else if(arr[i] < largest && arr[i] > slargest) {
                slargest = arr[i];
            }
        }
        return slargest;
    }
    public static int secondSmallestNum(int arr[]) {
        int smallest = arr[0];
        int ssmallest = Integer.MAX_VALUE;
        for(int i=1;i<arr.length;i++) {
            if(arr[i] < smallest) {
                ssmallest = smallest;
                smallest = arr[i];
            }
            else if(arr[i] != smallest && arr[i] < ssmallest) {
                ssmallest = arr[i];
            } 
        }
        return ssmallest;
    }
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 7, 7, 5 };
        System.out.println(SecondLargestNum(arr));
        System.out.println(secondSmallestNum(arr));
        //Better Approach -> two for loops O(N) + O(N) = O(2N)
        // int max = Integer.MIN_VALUE;
        // for (int i = 0; i < arr.length; i++) {
        //     if (arr[i] > max) {
        //         max = arr[i];
        //     }
        // }
        // int smax = Integer.MIN_VALUE;
        // for (int i = 0; i < arr.length; i++) {
        //     if (arr[i] != max && arr[i] > smax) {
        //         smax = arr[i];
        //     }
        // }
        // System.out.println(smax);

    }
}
