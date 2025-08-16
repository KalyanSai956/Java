package Arrays;
//import java.util.HashSet;

import java.util.ArrayList;

public class UnionofTwoSortedArr {
    public static ArrayList<Integer> Union(int arr1[],int arr2[]) {
        ArrayList<Integer> temp = new ArrayList<>();
        int n1 = arr1.length;
        int n2 = arr2.length;
        int i=0,j=0;
        while(i<n1 && j<n2) {
            if(arr1[i] <= arr2[j]) {
                if(temp.size() == 0 || temp.get(temp.size()-1)!= arr1[i]) {
                    temp.add(arr1[i]);
                }
                i++;
            } else {
                if(temp.size() == 0 || temp.get(temp.size()-1)!= arr2[j]) {
                    temp.add(arr2[j]);
                }
                j++;
            }
        }
        while(j<n2) {
            if(temp.get(temp.size()-1)!= arr2[j]) {
                temp.add(arr2[j]);
            }
            j++;
        } 
        while(i<n1) {
            if(temp.get(temp.size()-1)!= arr1[i]) {
                temp.add(arr1[i]);
            }
            i++;
        } 
        return temp;
    }
    public static void main(String[] args) {
        int arr1[] = {1,2,3,2,3,4};
        int arr2[] = {1,2,3,4,5,6};
        ArrayList<Integer> temp = Union(arr1,arr2);
        for(int val:temp) {
            System.out.print(val + " ");
        }
        //BruteForce
        // HashSet<Integer> set = new HashSet<>();
        // for(int i=0;i<arr1.length;i++) {
        //     set.add(arr1[i]);
        // }
        // for(int i=0;i<arr2.length;i++) {
        //     set.add(arr2[i]);
        // }
        // int arr[] = new int[set.size()];
        // int count = 0;
        // for(int x : set) {
        //     arr[count] = x;
        //     count++;
        // }
        // for(int i=0;i<arr.length;i++) {
        //     System.out.print(arr[i] + " ");
        // }
        
    }
}
