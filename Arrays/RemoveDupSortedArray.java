package Arrays;

//import java.util.HashSet;

public class RemoveDupSortedArray {
    public static int removeDuplicates(int arr[]) {
        int i=0;
        for(int j=1;j<arr.length;j++) {
            if(arr[j] != arr[i]) {
                arr[i+1] = arr[j];
                i++;
            }
        }
        return i+1;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,2,3,4,4,5};
        int k = removeDuplicates(arr);
        for(int i=0;i<k;i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        //BruteForce
        // HashSet<Integer> set = new HashSet<>(); -> Nlog(N) + N
        // for(int i=0;i<arr.length;i++) {
        //     set.add(arr[i]);
        // }
        // int k = set.size();
        // int count = 0;
        // for(int x : set) {
        //     arr[count] = x;
        //     count++;
        // }
        // for(int i=0;i<k;i++) {
        //     System.out.println(arr[i]);
        // }

    }
}
