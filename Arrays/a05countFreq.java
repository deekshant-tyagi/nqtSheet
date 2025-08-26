import java.util.*;

// count freq of each element
public class a05countFreq {
    static void countFreq(int arr[]) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            // if (map.containsKey(arr[i])) {
            //     map.put(arr[i], map.get(arr[i]) + 1);
            // } else {
            //     map.put(arr[i], 1);
            // }
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        for (Integer key : map.keySet()) {
            System.out.println(key + "->" + map.get(key));
        }
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 3, 1, 4, 2, 3, 3, 3, 4, 5 };
        countFreq(arr);
    }
}
