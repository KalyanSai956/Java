package DynamicProgramming;

import java.util.Arrays;

public class FrogJump {
    //Memoization
    public static int f(int index,int heights[],int dp[]) {
        if(index == 0) {
            return 0;
        }
        if(dp[index] != -1) {
            return dp[index];
        }
        int left = f(index-1,heights,dp) + Math.abs(heights[index] - heights[index-1]); 
        int right = Integer.MAX_VALUE;
        if(index > 1) {
            right = f(index-2,heights,dp) + Math.abs(heights[index] - heights[index-2]); 
        }
        return dp[index] = Math.min(left,right);
        }
    //Tabulation
    public static int ftabulation(int n,int heights[],int dp[]) {
        for(int i=1;i<heights.length;i++) {
            int fs = dp[i-1] + Math.abs(heights[i] - heights[i-1]);
            int ss = Integer.MAX_VALUE;
            if(i>1) {
                ss = dp[i-2] + Math.abs(heights[i] - heights[i-2]); 
            }
            dp[i] = Math.min(fs,ss);
        }
        return dp[n-1];
    }
    //Recurrsion
    // public static int f(int index,int heights[]) {
    // if(index == 0) {
    //     return 0;
    // }
    // int left = f(index-1,heights) + Math.abs(heights[index] - heights[index-1]); 
    // int right = Integer.MAX_VALUE;
    // if(index > 1) {
    //     right = f(index-2,heights) + Math.abs(heights[index] - heights[index-2]); 
    // }
    // return Math.min(left,right);
    // }
    public static void main(String[] args) {
        int heights[] = {10,20,30,10};
        int n = heights.length;
        int dp[] = new int[n+1];
        //Arrays.fill(dp,-1); //Memoization 
        Arrays.fill(dp,0);//Tabulation
        //int index = n-1;
        //System.out.println(f(index,heights));
        System.out.println(ftabulation(n,heights,dp));
    }
}
