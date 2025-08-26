import java.util.*;
// Problem Statement: Given an integer array sorted in non-decreasing order, remove the duplicates {in place} such that each unique element appears only once. The relative order of the elements should be kept the same.

// If there are k elements after removing the duplicates, then the first k elements of the array should hold the final result. It does not matter what you leave beyond the first k elements.

// Note: Return k after placing the final result in the first k slots of the array.
public class a10remDupSorted {
    //1- using hashSet
    static void remDup(int arr[]){
        HashSet<Integer> set = new HashSet<>();
        for (int ele : arr) {
            set.add(ele);
        }
        // System.out.println(set);
        // for (Integer value : set) {
        //     System.out.println(value);
        // }

        // as it is mentioned in question we have to rem dup in place tech.
        int k = set.size();
        int j = 0;
        for (Integer ele : set) {
            arr[j] = ele;
            j++;
        }
        for (int i = 0; i < k; i++) {
            System.out.println(arr[i]);
        }
    }

    //2-using two pointer (sorted array only)
    static int remDuplicates(int arr[]){
        int i = 0;
        for(int j=1; j<arr.length; j++){
            if (arr[i]!=arr[j]) {
                i++;
                arr[i] = arr[j];
            }
        }
        return i+1;
    }
    public static void main(String[] args) {
        // int arr[] = { 1,1,1,2,2,3,3,3,3,4,4};
        int arr[] = {1,1,2,2,2,3,3};
        
        // remDup(arr);
        int k = remDuplicates(arr);
        for(int i=0; i<k; i++){
            System.out.println(arr[i]);
        }
    }
}
