package GreedyAlgorithms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
//If the end array is not sorted we must sort it
public class ActivitySelection2 {
    public static void main(String[] args) {
        int start[] = {1,3,0,5,8,5};
        int end[] = {4,2,6,9,7,9};
        int activities[][] = new int[start.length][3];
        for(int i=0;i<start.length;i++) {
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }
        Arrays.sort(activities,Comparator.comparingDouble(O -> O[2]));
        int maxact = 0;
        ArrayList<Integer> list = new ArrayList<>();
        maxact=1;
        list.add(activities[0][0]);
        int lastindex = activities[0][2];
        for(int i=1;i<end.length;i++) {
            if(activities[i][1] >= lastindex) {
                maxact++;
                list.add(activities[i][0]);
                lastindex = activities[i][2];
            }
        }
        System.out.println("Maximum Activities: "+maxact);
        for(int i=0;i<list.size();i++) {
            System.out.print("A"+list.get(i)+" ");
        }
        System.out.println();
    }
}
