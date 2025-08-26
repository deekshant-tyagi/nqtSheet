import java.util.*;
public class a12findDup {

    // 1- use hashSet of hashmap
    static void remDup(int arr[]){
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> list  = new ArrayList<>();
        for (int ele : arr) {
            if (set.contains(ele)) {
                list.add(ele);
            }else{
                set.add(ele);
            }
        }
        // System.out.println(set);
        for(int dup : list){
            System.out.print(dup+" ");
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
            if (mark[i] == 0) {
                System.out.print(arr[i]+" ");
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 2, 2, 3, 5};
        // removeDup(arr);
        remDup(arr);
    }

}
