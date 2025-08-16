package DynamicProgramming;

import java.util.Arrays;

public class MaximumSumNonAdajacent {
    public static int sumOfNonAdjacentRec(int arr[], int ind) {
        if (ind == 0) {
            return arr[ind];
        }
        if (ind < 0) {
            return 0;
        }
        int pick = arr[ind] + sumOfNonAdjacentRec(arr, ind - 2);
        int nopick = 0 + sumOfNonAdjacentRec(arr, ind - 1);
        return Math.max(pick, nopick);
    }

    public static int sumOfNonAdjacentMemo(int arr[], int ind, int dp[]) {
        if (ind == 0) {
            return arr[ind];
        }
        if (ind < 0) {
            return 0;
        }
        if (dp[ind] != -1) {
            return dp[ind];
        }
        int pick = arr[ind] + sumOfNonAdjacentMemo(arr, ind - 2, dp);
        int nopick = 0 + sumOfNonAdjacentMemo(arr, ind - 1, dp);
        return dp[ind] = Math.max(pick, nopick);
    }

    public static int sumOfNonAdjacentTab(int arr[], int dp[]) {
        dp[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            int pick = arr[i];
            if (i > 1) {
                pick = pick + dp[i - 2];
            }
            int notpick = dp[i - 1];
            dp[i] = Math.max(pick, notpick);
        }
        return dp[arr.length - 1];
    }

    public static int spaceOptimization(int arr[]) {
        // Initialize variables to keep track of the maximum sums at the current and
        // previous positions.
        int prev = arr[0];
        int prev2 = 0;
        // Iterate through the array starting from the second element.
        for (int i = 1; i < arr.length; i++) {
            // Calculate the maximum sum by either picking the current element or not
            // picking it.
            int pick = arr[i];

            // If there are at least two elements before the current element, add the value
            // from prev2.
            if (i > 1)
                pick += prev2;

            // The non-pick option is to use the maximum sum from the previous position.
            int nonPick = prev;

            // Calculate the maximum sum for the current position and update prev and prev2.
            int cur_i = Math.max(pick, nonPick);
            prev2 = prev;
            prev = cur_i;
        }
        return prev;
    }
    public static void main(String[] args) {
        int arr[] = { 2, 1, 4, 9 };
        int ind = arr.length - 1;
        int dp[] = new int[arr.length];
        // Arrays.fill(dp,-1);
        Arrays.fill(dp, 0);
        System.out.println(sumOfNonAdjacentRec(arr, ind));
        // System.out.println(sumOfNonAdjacentMemo(arr, ind, dp));
        System.out.println(sumOfNonAdjacentTab(arr, dp));
        System.out.println(spaceOptimization(arr));
    }
}
