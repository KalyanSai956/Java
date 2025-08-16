package Arrays;

//import java.util.HashMap;

public class Numberappearsonce {
    //BruteForce
    // public static void numberappear(int arr[],HashMap<Integer,Integer> map,int k) {
    //     for(int i=0;i<arr.length;i++) {
    //         int num = arr[i];
    //         map.put(num,map.getOrDefault(num,0)+1);
    //     }
    //     for(int key : map.keySet()) {
    //         if(map.get(key) == k) {
    //             System.out.println(key);
    //         }
    //     }
    // }
    public static void numberappear(int arr[]) {
        int xor = 0;
        for(int i=0;i<arr.length;i++) {
            xor = xor ^ arr[i];
        }
        System.out.println(xor);
    }
    public static void main(String[] args) {
        int arr[] = {1,1,2,2,3,4,4};
        // HashMap<Integer,Integer> map = new HashMap<>();
        // int k = 1;
        numberappear(arr);
        //BruteForce
        // for(int i=0;i<arr.length;i++) {
        //     int num = arr[i];
        //     int count = 0;
        //     for(int j=0;j<arr.length;j++) {
        //         if(arr[j] == num) {
        //             count++;
        //         }
        //     }
        //     if(count == 1) {
        //         System.out.println(num);
        //     } 
        // }

    }
}
