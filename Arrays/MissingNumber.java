package Arrays;

public class MissingNumber {
    public static int findMissingNumber(int arr[],int n) {
        int sum = n*(n+1)/2;
        int sum2 = 0;
        for(int i=0;i<n-1;i++) {
            sum2 = sum2 + arr[i];
        }
        return sum - sum2;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,7};
        int n = arr.length+1;
        System.out.println(findMissingNumber(arr,n));
        // //Bruteforce
        // for(int i=1;i<n;i++) {
        //     int flag = 0;
        //     for(int j=0;j<n-1;j++) {
        //         if(arr[j] == i) {
        //             flag = 1;
        //             break;
        //         }
        //     }
        //     if(flag == 0) {
        //         System.out.println(i);
        //     }
        // }

        //Better
        // int hash[] = new int[n + 1];
        // for (int i = 0; i < n - 1; i++)
        //     hash[arr[i]]++;
        // for (int i = 1; i <= n; i++) {
        //     if (hash[i] == 0) {
        //         System.out.println(i);
        //     }
        // }
    }
}
