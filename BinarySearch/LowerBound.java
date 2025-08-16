package BinarySearch;

public class LowerBound {
    public static int lowerBound(int arr[],int n) {
        int l=0,h=arr.length-1;
        int ans = n;
        while(l<=h) {
            int mid = l + (h-l)/2;
            if(arr[mid] > n) {
                ans = mid;
                h = mid-1;
            } else {
                l = mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,3,5,8,8,10,10,11};
        int n = 9;
        int result = lowerBound(arr, n);
        System.out.println("Lower bound of " + n + " is at index: " + result);
    }
}
