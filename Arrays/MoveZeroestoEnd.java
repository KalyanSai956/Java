package Arrays;

//import java.util.ArrayList;

public class MoveZeroestoEnd {
    public static void MoveZeroes1(int arr[]) {
        int j = 0;
        for(int i=0;i<arr.length;i++) {
            if(arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
    }
    public static void MoveZeroes2(int arr[]) {
        int j = -1;
        for(int i=0;i<arr.length;i++) {
            if(arr[i] == 0) {
                j = i;
                break;
            }
        }
        for(int i=j+1;i<arr.length;i++) {
            if(arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {0, 1, 9, 8, 4, 0, 0, 2, 7, 0, 6, 0, 9};
        int n = arr.length;
       // MoveZeroes1(arr);
        MoveZeroes2(arr);
        for(int i=0;i<n;i++) {
            System.out.print(arr[i] + " ");
        }
        //BruteForce
        // ArrayList<Integer> temp = new ArrayList<>();
        // for(int i=0;i<n;i++) {
        //     if(arr[i] != 0) {
        //         temp.add(arr[i]);
        //     }
        // }
        // for(int i=0;i<temp.size();i++) {
        //     arr[i] = temp.get(i);
        // }
        // for(int i=temp.size();i<n;i++) {
        //     arr[i] = 0;
        // }
        // for(int i=0;i<n;i++) {
        //     System.out.print(arr[i] + " ");
        // }
    }
}
