package GreedyAlgorithms;

import java.util.ArrayList;

public class ActivitySelection {
    public static void main(String[] args) {
        int start[] = {1,3,0,5,8,5};
        int end[] = {2,4,6,7,9,9};
        int maxact = 0;
        ArrayList<Integer> list = new ArrayList<>();
        maxact = 1;;
        list.add(0);
        int lastindex = end[0];
        for(int i=1;i<end.length;i++) {
            if(start[i] >= lastindex) {
                maxact++;
                list.add(i);
                lastindex = end[i];
            }
        }
        System.out.println("Maximum Activities: "+maxact);
        for(int i=0;i<list.size();i++) {
            System.out.print("A"+list.get(i)+" ");
        }
        System.out.println();


    }   
}
