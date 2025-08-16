package SlidingWindow2Pointer;

public class HighestSubArraySumLength3 {
    public static int SubarraySum(int arr[]) {
        int l = 0;
        int ans = 0;
        int temp = 0;
        for(int r=0;r<arr.length;r++) {
            temp += arr[r];
            while(r-l == 3) {
                temp -= arr[l];
                l++;
            }
            ans = Math.max(ans,temp);
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {5,9,1,8,7};
        System.out.println(SubarraySum(arr));
        //BruteForce
        // int n = arr.length;
        // int sl = 3;
        // int ans = 0;
        // for(int i=0;i<n-sl+1;i++) {
        //     int j = i+sl-1;
        //     int temp = 0;
        //     for(int k=i;k<=j;k++) {
        //         temp+=arr[k];
        //     }
        //     ans = Math.max(ans,temp);
        // }
        // System.out.println(ans);
    }
}
