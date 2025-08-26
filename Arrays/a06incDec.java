import java.util.*;
// Problem Statement: Rearrange the array such that the first half is arranged in increasing order, and the second half is arranged in decreasing order
public class a06incDec {

    static void reIncAndDec(int arr[]){
        Arrays.sort(arr);
        for(int i=0; i<arr.length/2; i++){
            System.out.println(arr[i]);
        }
        for(int i=arr.length-1; i>=arr.length/2; i--){
            System.out.println(arr[i]);
        }
    }
    public static void main(String[] args){
        int arr[] = { 4, 2, 8, 6, 15, 5, 9, 20};
        reIncAndDec(arr);
    }
}
