import java.util.*;

public class a11remDupUnsSort {
    // 1- use hashSet of hashmap
    static void remDup(int arr[]){
        HashSet<Integer> set = new HashSet<>();
        for (int ele : arr) {
            set.add(ele);
        }
        // System.out.println(set);
        for(Integer no : set){
            System.out.print(no+" ");
        }
    }
    // 2- using loops
    static void removeDup(int arr[]) {
        int n = arr.length;
        int mark[] = new int[n];
        for (int i = 0; i < n; i++) {
            mark[i] = 1;
        }
        for (int i = 0; i < n; i++) {
            if (mark[i] == 1) {
                for (int j = i + 1; j < n; j++) {
                    if (arr[i] == arr[j]) {
                        mark[j] = 0;
                    }
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if (mark[i] == 1) {
                System.out.print(arr[i]+" ");
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = { 4, 3, 9, 2, 4, 1, 10, 89, 34,1 };
        // removeDup(arr);
        remDup(arr);
    }
}
