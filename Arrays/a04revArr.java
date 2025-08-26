import java.util.*;
// problem - reverse the array
public class a04revArr {
    // 1st way
    static void reverse(int arr[]) {
        int n = arr.length - 1;
        for (int i = n; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }

    // 2nd way - using two pointers
    static void revArr(int arr[]) {
        int p1 = 0;
        int p2 = arr.length - 1;
        while (p1 < p2) {
            int temp = arr[p1];
            arr[p1] = arr[p2];
            arr[p2] = temp;
            p1++;
            p2--;
        }
        for (int ele : arr) {
            System.out.println(ele);
        }
    }

    // 3rd rec way Function to reverse array using recursion
    static void reverseArray(int arr[], int start, int end) {
        if (start < end) {
            int tmp = arr[start];
            arr[start] = arr[end];
            arr[end] = tmp;
            reverseArray(arr, start + 1, end - 1);
        }
        for (int ele : arr) {
            System.out.println(ele);
        }
    }

     //4 - Reverse array using library function
   static void reverseArrayy(Integer arr[]) {
      //fetching array as list object
      //reversing the fetched object
      Collections.reverse(Arrays.asList(arr));
   }

    public static void main(String[] args) {
        int arr[] = { 5, 4, 3, 2, 1 };
        // reverse(arr);
        revArr(arr);
    }
}
