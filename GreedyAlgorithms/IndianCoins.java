package GreedyAlgorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class IndianCoins {
    public static void main(String[] args) {
        Integer coins[] = {1,2,5,10,20,50,100,500,2000};
        Arrays.sort(coins,Comparator.reverseOrder());
        int count_coins = 0;
        int amount = 590;
        ArrayList<Integer> l = new ArrayList<>();
        for(int i=0;i<coins.length;i++) {
            if(coins[i] <= amount) {
                while(coins[i] <= amount) {
                    count_coins++;
                    l.add(coins[i]);
                    amount -= coins[i]; 
                }
            }
        }
        System.out.println(count_coins);
        for(int i=0;i<l.size();i++) {
            System.out.print(l.get(i)+" ");
        }
        System.out.println();
    }
}
