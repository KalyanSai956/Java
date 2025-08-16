package SlidingWindow2Pointer;

import java.util.Arrays;

public class ArrayPartition { //561 LeetCode
    //Maximum possible sum
    // (1,4) ,(2,3) -> min(1,4) + min(2,3) = 1+2=3
    // (1,2) , (3,4) - > min(1,2) + min(3,4) = 1+3 = 4 - Sorted Array
    public static void main(String[] args) {
        int arr[] = {1,4,3,2};
        Arrays.sort(arr);
        int ans = 0;
        for(int i=0;i<arr.length;i=i+2) {
            ans = ans + arr[i];
        }
        System.out.println(ans);


    }
}
